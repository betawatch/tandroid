// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b79 extends ImageReceiver {
    public final /* synthetic */ d79 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b79(d79 d79Var) {
        super(null);
        this.Q1 = d79Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
