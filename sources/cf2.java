// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cf2 extends ea2 {
    @Override // ea2, fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, fa2, lm1, yq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, fa2, lm1
    public sa7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.F;
    }

    @Override // ea2, fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ea2, fa2, lm1, yq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // lm1
    public TextPaint getTextLayoutPaint() {
        int i;
        ab7 messageObject = getMessageObject();
        return (this.f0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) U("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // ea2
    public final h61 l0() {
        return new nz7(this, getCurrentAccount(), getResourcesProvider());
    }
}
