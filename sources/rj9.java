// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rj9 extends ImageReceiver {
    public final /* synthetic */ tj9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj9(tj9 tj9Var) {
        super(null);
        this.Q1 = tj9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
