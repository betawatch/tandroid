// default package

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class re2 extends z92 {
    @Override // z92, aa2, pm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // z92, aa2, pm1, er5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // z92, aa2, pm1
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override // pm1
    public vb2 getItemType() {
        return vb2.I;
    }

    @Override // z92, aa2, pm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // z92, aa2, pm1, er5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // pm1
    public TextPaint getTextLayoutPaint() {
        int i;
        dc7 messageObject = getMessageObject();
        return (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) ? (TextPaint) S("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // z92
    public final p61 m0() {
        return new a18(this, getCurrentAccount(), getResourcesProvider());
    }
}
