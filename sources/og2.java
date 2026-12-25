// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class og2 extends gc2 {
    @Override // do1
    public final void c0(qh7 qh7Var, boolean z) {
        super.c0(qh7Var, z || (qh7Var != null && qh7Var.D == 21));
    }

    @Override // gc2, hc2, do1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // gc2, hc2, do1, ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // gc2, hc2, do1
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override // do1
    public ee2 getItemType() {
        return ee2.J;
    }

    @Override // gc2, hc2, do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // gc2, hc2, do1, ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // gc2
    public final w71 k0() {
        return new g28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // gc2, hc2, do1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qh7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.c0(messageObject, true);
    }
}
