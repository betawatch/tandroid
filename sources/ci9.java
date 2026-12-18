// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ci9 extends ImageReceiver {
    public final /* synthetic */ ei9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci9(ei9 ei9Var) {
        super(null);
        this.Q1 = ei9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
