// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cf2 extends ea2 {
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
        return bc2.F;
    }

    @Override // ea2, fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ea2, fa2, lm1, br5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // lm1
    public TextPaint getTextLayoutPaint() {
        int i;
        db7 messageObject = getMessageObject();
        return (this.f0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) U("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // ea2
    public final h61 l0() {
        return new qz7(this, getCurrentAccount(), getResourcesProvider());
    }
}
