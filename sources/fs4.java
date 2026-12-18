// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fs4 extends ImageView implements gs4 {
    @Override // gs4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(lq2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
