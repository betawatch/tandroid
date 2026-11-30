// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ll4 extends ImageView implements ml4 {
    @Override // ml4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(en2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
