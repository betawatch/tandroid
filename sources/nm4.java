// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nm4 extends ImageView implements om4 {
    @Override // om4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(yn2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
