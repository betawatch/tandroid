// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ri9 extends ImageReceiver {
    public final /* synthetic */ ti9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri9(ti9 ti9Var) {
        super(null);
        this.Q1 = ti9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
