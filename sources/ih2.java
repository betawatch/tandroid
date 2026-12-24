// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ih2 extends ic2 {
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
        return fe2.I;
    }

    @Override // ic2, jc2, fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ic2, jc2, fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fo1
    public TextPaint getTextLayoutPaint() {
        int i;
        fi7 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) Q("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // ic2
    public final y71 k0() {
        return new g78(this, getCurrentAccount(), getResourcesProvider());
    }
}
