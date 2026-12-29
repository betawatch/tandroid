// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hp4 extends ImageView implements ip4 {
    @Override // ip4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(so2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
