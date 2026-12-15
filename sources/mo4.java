// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mo4 extends ImageView implements no4 {
    @Override // no4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(hp2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
