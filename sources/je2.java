// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class je2 extends ea2 {
    @Override // lm1
    public final void e0(db7 db7Var, boolean z) {
        super.e0(db7Var, z || (db7Var != null && db7Var.D == 21));
    }

    @Override // ea2, fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, fa2, lm1, br5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, fa2, lm1
    public va7 getCurrentPosition() {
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

    @Override // ea2, fa2, lm1, br5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ea2
    public final h61 l0() {
        return new fv7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // ea2, fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        db7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.e0(messageObject, true);
    }
}
