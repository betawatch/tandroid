// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lo4 extends ImageView implements mo4 {
    @Override // mo4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(fp2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
