// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qa9 extends ImageReceiver {
    public final /* synthetic */ sa9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa9(sa9 sa9Var) {
        super(null);
        this.Q1 = sa9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
