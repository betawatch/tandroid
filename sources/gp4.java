// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gp4 extends ImageView implements hp4 {
    @Override // hp4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(ro2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
