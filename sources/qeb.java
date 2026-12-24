// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qeb extends ImageReceiver {
    public final /* synthetic */ k0c J1;
    public final /* synthetic */ reb K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qeb(reb rebVar, k0c k0cVar) {
        super(null);
        this.K1 = rebVar;
        this.J1 = k0cVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        reb rebVar = this.K1;
        ImageView imageView = rebVar.K;
        if ((drawable instanceof BitmapDrawable) && rebVar.L == 0) {
            int K0 = bm.K0(((BitmapDrawable) drawable).getBitmap());
            rebVar.L = K0;
            if (K0 == -1 || K0 == 0) {
                int i3 = p0c.k5;
                k0c k0cVar = this.J1;
                rebVar.L = p0c.u0(i3, k0cVar);
                r1c.B(imageView, p0c.Z(bm.M(12.0f), rebVar.L), r1c.M(i3), k0cVar);
            } else {
                imageView.setBackground(p0c.Z(bm.M(12.0f), rebVar.L));
            }
            invalidate();
        }
        return super.f0(drawable, str, i, z, i2);
    }
}
