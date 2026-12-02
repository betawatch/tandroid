// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nm4 extends ImageView implements om4 {
    @Override // om4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(yn2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
