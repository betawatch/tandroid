// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hd2 extends s82 {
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
        return na2.I;
    }

    @Override // s82, t82, wl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // s82, t82, wl1, yn5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // wl1
    public TextPaint getTextLayoutPaint() {
        int i;
        z77 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) P("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // s82
    public final d61 k0() {
        return new tw7(this, getCurrentAccount(), getResourcesProvider());
    }
}
