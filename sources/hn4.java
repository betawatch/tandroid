// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hn4 extends ImageView implements in4 {
    @Override // in4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(lo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
