// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jt4 extends ImageView implements kt4 {
    @Override // kt4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(mr2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
