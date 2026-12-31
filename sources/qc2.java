// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qc2 extends s82 {
    @Override // wl1
    public final void c0(z77 z77Var, boolean z) {
        super.c0(z77Var, z || (z77Var != null && z77Var.D == 21));
    }

    @Override // s82, t82, wl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // s82, t82, wl1, yn5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // s82, t82, wl1
    public r77 getCurrentPosition() {
        return null;
    }

    @Override // wl1
    public na2 getItemType() {
        return na2.J;
    }

    @Override // s82, t82, wl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // s82, t82, wl1, yn5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // s82
    public final d61 k0() {
        return new hs7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // s82, t82, wl1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z77 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.c0(messageObject, true);
    }
}
