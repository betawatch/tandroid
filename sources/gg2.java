// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gg2 extends zb2 {
    @Override // yn1
    public final void c0(hh7 hh7Var, boolean z) {
        super.c0(hh7Var, z || (hh7Var != null && hh7Var.D == 21));
    }

    @Override // zb2, ac2, yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // zb2, ac2, yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // zb2, ac2, yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.J;
    }

    @Override // zb2, ac2, yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // zb2, ac2, yn1, pw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // zb2
    public final r71 l0() {
        return new a28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // zb2, ac2, yn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hh7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.c0(messageObject, true);
    }
}
