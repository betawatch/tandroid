// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sk9 extends ImageReceiver {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof qi9) {
                    ((qi9) drawable).J(0, false, true);
                }
                return super.g0(drawable, str, i, z, i2);
            default:
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (g0 && (drawable instanceof qi9)) {
                    qi9 qi9Var = (qi9) drawable;
                    qi9Var.J(0, false, true);
                    qi9Var.stop();
                }
                return g0;
        }
    }
}
