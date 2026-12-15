// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tcb extends ImageReceiver {
    public final /* synthetic */ yxb K1;
    public final /* synthetic */ ucb L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcb(ucb ucbVar, yxb yxbVar) {
        super(null);
        this.L1 = ucbVar;
        this.K1 = yxbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        ucb ucbVar = this.L1;
        ImageView imageView = ucbVar.K;
        if ((drawable instanceof BitmapDrawable) && ucbVar.L == 0) {
            int J0 = bm.J0(((BitmapDrawable) drawable).getBitmap());
            ucbVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = cyb.k5;
                yxb yxbVar = this.K1;
                ucbVar.L = cyb.u0(i3, yxbVar);
                ezb.B(imageView, cyb.Y(bm.M(12.0f), ucbVar.L), ezb.M(i3), yxbVar);
            } else {
                imageView.setBackground(cyb.Y(bm.M(12.0f), ucbVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
