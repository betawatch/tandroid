// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ql4 extends ImageView implements rl4 {
    @Override // rl4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(fn2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
