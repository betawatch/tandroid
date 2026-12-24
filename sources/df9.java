// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class df9 extends ImageReceiver {
    public final /* synthetic */ byte J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df9(View view, byte b) {
        super(view);
        this.J1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.J1) {
            case 0:
                if (drawable instanceof cd9) {
                    ((cd9) drawable).J(0, false, true);
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (f0 && (drawable instanceof cd9)) {
                    cd9 cd9Var = (cd9) drawable;
                    cd9Var.J(0, false, true);
                    cd9Var.stop();
                }
                return f0;
        }
    }
}
