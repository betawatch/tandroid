// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jc9 extends ImageReceiver {
    public final /* synthetic */ lc9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc9(lc9 lc9Var) {
        super(null);
        this.Q1 = lc9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
