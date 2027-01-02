// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mc2 extends b82 {
    @Override // b82, c82, pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // b82, c82, pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // b82, c82, pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.I;
    }

    @Override // b82, c82, pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // b82, c82, pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // pl1
    public TextPaint getTextLayoutPaint() {
        int i;
        n57 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) P("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // b82
    public final x51 k0() {
        return new du7(this, getCurrentAccount(), getResourcesProvider());
    }
}
