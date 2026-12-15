// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cf2 extends ea2 {
    @Override // ea2, fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, fa2, lm1, zq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, fa2, lm1
    public ta7 getCurrentPosition() {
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

    @Override // ea2, fa2, lm1, zq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // lm1
    public TextPaint getTextLayoutPaint() {
        int i;
        bb7 messageObject = getMessageObject();
        return (this.f0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) U("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // ea2
    public final h61 l0() {
        return new oz7(this, getCurrentAccount(), getResourcesProvider());
    }
}
