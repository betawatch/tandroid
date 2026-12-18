// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dk9 extends ImageReceiver {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof bi9) {
                    ((bi9) drawable).J(0, false, true);
                }
                return super.g0(drawable, str, i, z, i2);
            default:
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (g0 && (drawable instanceof bi9)) {
                    bi9 bi9Var = (bi9) drawable;
                    bi9Var.J(0, false, true);
                    bi9Var.stop();
                }
                return g0;
        }
    }
}
