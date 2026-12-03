// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class in4 extends ImageView implements jn4 {
    @Override // jn4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(mo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
