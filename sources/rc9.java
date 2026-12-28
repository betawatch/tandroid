// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rc9 extends ImageReceiver {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rc9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof pa9) {
                    ((pa9) drawable).J(0, false, true);
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (f0 && (drawable instanceof pa9)) {
                    pa9 pa9Var = (pa9) drawable;
                    pa9Var.J(0, false, true);
                    pa9Var.stop();
                }
                return f0;
        }
    }
}
