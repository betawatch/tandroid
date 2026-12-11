// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aa9 extends ImageReceiver {
    public final /* synthetic */ ca9 K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa9(ca9 ca9Var) {
        super(null);
        this.K1 = ca9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.K1.c();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
