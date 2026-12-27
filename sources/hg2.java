// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hg2 extends ac2 {
    @Override // zn1
    public final void c0(vh7 vh7Var, boolean z) {
        super.c0(vh7Var, z || (vh7Var != null && vh7Var.D == 21));
    }

    @Override // ac2, bc2, zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ac2, bc2, zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ac2, bc2, zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public xd2 getItemType() {
        return xd2.J;
    }

    @Override // ac2, bc2, zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ac2, bc2, zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ac2
    public final s71 l0() {
        return new o28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // ac2, bc2, zn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vh7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.c0(messageObject, true);
    }
}
