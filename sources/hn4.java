// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hn4 extends ImageView implements in4 {
    @Override // in4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(lo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
