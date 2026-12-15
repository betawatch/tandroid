// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ucb extends ImageReceiver {
    public final /* synthetic */ ayb K1;
    public final /* synthetic */ vcb L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucb(vcb vcbVar, ayb aybVar) {
        super(null);
        this.L1 = vcbVar;
        this.K1 = aybVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        vcb vcbVar = this.L1;
        ImageView imageView = vcbVar.K;
        if ((drawable instanceof BitmapDrawable) && vcbVar.L == 0) {
            int J0 = bm.J0(((BitmapDrawable) drawable).getBitmap());
            vcbVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = eyb.k5;
                ayb aybVar = this.K1;
                vcbVar.L = eyb.u0(i3, aybVar);
                gzb.B(imageView, eyb.Y(bm.M(12.0f), vcbVar.L), gzb.M(i3), aybVar);
            } else {
                imageView.setBackground(eyb.Y(bm.M(12.0f), vcbVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
