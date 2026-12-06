// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sn4 extends ImageView implements tn4 {
    @Override // tn4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(qo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
