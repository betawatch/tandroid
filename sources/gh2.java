// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gh2 extends gc2 {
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
        return ee2.I;
    }

    @Override // gc2, hc2, do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // gc2, hc2, do1, ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // do1
    public TextPaint getTextLayoutPaint() {
        int i;
        qh7 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) Q("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // gc2
    public final w71 k0() {
        return new s68(this, getCurrentAccount(), getResourcesProvider());
    }
}
