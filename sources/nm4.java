// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nm4 extends ImageView implements om4 {
    @Override // om4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(yn2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
