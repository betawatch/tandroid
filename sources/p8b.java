// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p8b extends ImageReceiver {
    public final /* synthetic */ rtb K1;
    public final /* synthetic */ q8b L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8b(q8b q8bVar, rtb rtbVar) {
        super(null);
        this.L1 = q8bVar;
        this.K1 = rtbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        q8b q8bVar = this.L1;
        ImageView imageView = q8bVar.K;
        if ((drawable instanceof BitmapDrawable) && q8bVar.L == 0) {
            int J0 = ol.J0(((BitmapDrawable) drawable).getBitmap());
            q8bVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = wtb.q5;
                rtb rtbVar = this.K1;
                q8bVar.L = wtb.v0(i3, rtbVar);
                uub.B(imageView, wtb.b0(ol.M(12.0f), q8bVar.L), uub.M(i3), rtbVar);
            } else {
                imageView.setBackground(wtb.b0(ol.M(12.0f), q8bVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
