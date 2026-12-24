// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cf2 extends da2 {
    @Override // da2, ea2, im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // da2, ea2, im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // da2, ea2, im1
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override // im1
    public ac2 getItemType() {
        return ac2.F;
    }

    @Override // da2, ea2, im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // da2, ea2, im1, mr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // im1
    public TextPaint getTextLayoutPaint() {
        int i;
        fc7 messageObject = getMessageObject();
        return (this.f0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) T("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // da2
    public final e61 l0() {
        return new u08(this, getCurrentAccount(), getResourcesProvider());
    }
}
