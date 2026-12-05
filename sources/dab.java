// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dab extends ImageReceiver {
    public final /* synthetic */ hvb K1;
    public final /* synthetic */ eab L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dab(eab eabVar, hvb hvbVar) {
        super(null);
        this.L1 = eabVar;
        this.K1 = hvbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        eab eabVar = this.L1;
        ImageView imageView = eabVar.K;
        if ((drawable instanceof BitmapDrawable) && eabVar.L == 0) {
            int J0 = pl.J0(((BitmapDrawable) drawable).getBitmap());
            eabVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = lvb.q5;
                hvb hvbVar = this.K1;
                eabVar.L = lvb.v0(i3, hvbVar);
                jwb.B(imageView, lvb.b0(pl.M(12.0f), eabVar.L), jwb.M(i3), hvbVar);
            } else {
                imageView.setBackground(lvb.b0(pl.M(12.0f), eabVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
