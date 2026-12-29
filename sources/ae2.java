// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ae2 extends z92 {
    @Override // pm1
    public final void e0(dc7 dc7Var, boolean z) {
        super.e0(dc7Var, z || (dc7Var != null && dc7Var.D == 21));
    }

    @Override // z92, aa2, pm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // z92, aa2, pm1, er5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // z92, aa2, pm1
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override // pm1
    public vb2 getItemType() {
        return vb2.J;
    }

    @Override // z92, aa2, pm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // z92, aa2, pm1, er5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // z92
    public final p61 m0() {
        return new pw7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // z92, aa2, pm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dc7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.e0(messageObject, true);
    }
}
