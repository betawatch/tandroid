// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qg2 extends ic2 {
    @Override // fo1
    public final void c0(fi7 fi7Var, boolean z) {
        super.c0(fi7Var, z || (fi7Var != null && fi7Var.D == 21));
    }

    @Override // ic2, jc2, fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ic2, jc2, fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ic2, jc2, fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override // fo1
    public fe2 getItemType() {
        return fe2.J;
    }

    @Override // ic2, jc2, fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ic2, jc2, fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ic2
    public final y71 k0() {
        return new t28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // ic2, jc2, fo1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fi7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.c0(messageObject, true);
    }
}
