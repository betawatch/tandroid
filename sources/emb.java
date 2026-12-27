// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class emb extends ImageReceiver {
    public final /* synthetic */ krd Q1;
    public final /* synthetic */ fmb R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emb(fmb fmbVar, krd krdVar) {
        super(null);
        this.R1 = fmbVar;
        this.Q1 = krdVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        fmb fmbVar = this.R1;
        ImageView imageView = fmbVar.N;
        if ((drawable instanceof BitmapDrawable) && fmbVar.O == 0) {
            int K0 = an.K0(((BitmapDrawable) drawable).getBitmap());
            fmbVar.O = K0;
            if (K0 == -1 || K0 == 0) {
                int i3 = ord.k5;
                krd krdVar = this.Q1;
                fmbVar.O = ord.u0(i3, krdVar);
                qsd.B(imageView, ord.Z(an.M(12.0f), fmbVar.O), qsd.M(i3), krdVar);
            } else {
                imageView.setBackground(ord.Z(an.M(12.0f), fmbVar.O));
            }
            invalidate();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
