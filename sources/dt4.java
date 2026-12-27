// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dt4 extends ImageView implements et4 {
    @Override // et4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(fr2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
