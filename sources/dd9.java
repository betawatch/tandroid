// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dd9 extends ImageReceiver {
    public final /* synthetic */ fd9 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd9(fd9 fd9Var) {
        super(null);
        this.J1 = fd9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.J1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
