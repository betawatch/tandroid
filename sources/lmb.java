// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lmb extends ImageReceiver {
    public final /* synthetic */ h8c Q1;
    public final /* synthetic */ mmb R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lmb(mmb mmbVar, h8c h8cVar) {
        super(null);
        this.R1 = mmbVar;
        this.Q1 = h8cVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        mmb mmbVar = this.R1;
        ImageView imageView = mmbVar.N;
        if ((drawable instanceof BitmapDrawable) && mmbVar.O == 0) {
            int K0 = cn.K0(((BitmapDrawable) drawable).getBitmap());
            mmbVar.O = K0;
            if (K0 == -1 || K0 == 0) {
                int i3 = l8c.k5;
                h8c h8cVar = this.Q1;
                mmbVar.O = l8c.u0(i3, h8cVar);
                n9c.B(imageView, l8c.Z(cn.M(12.0f), mmbVar.O), n9c.M(i3), h8cVar);
            } else {
                imageView.setBackground(l8c.Z(cn.M(12.0f), mmbVar.O));
            }
            invalidate();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
