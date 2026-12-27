// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rl9 extends ImageReceiver {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof qj9) {
                    ((qj9) drawable).J(0, false, true);
                }
                return super.g0(drawable, str, i, z, i2);
            default:
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (g0 && (drawable instanceof qj9)) {
                    qj9 qj9Var = (qj9) drawable;
                    qj9Var.J(0, false, true);
                    qj9Var.stop();
                }
                return g0;
        }
    }
}
