// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class flb extends ImageReceiver {
    public final /* synthetic */ bqd Q1;
    public final /* synthetic */ glb R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flb(glb glbVar, bqd bqdVar) {
        super(null);
        this.R1 = glbVar;
        this.Q1 = bqdVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        glb glbVar = this.R1;
        ImageView imageView = glbVar.N;
        if ((drawable instanceof BitmapDrawable) && glbVar.O == 0) {
            int K0 = an.K0(((BitmapDrawable) drawable).getBitmap());
            glbVar.O = K0;
            if (K0 == -1 || K0 == 0) {
                int i3 = fqd.k5;
                bqd bqdVar = this.Q1;
                glbVar.O = fqd.u0(i3, bqdVar);
                hrd.B(imageView, fqd.Z(an.M(12.0f), glbVar.O), hrd.M(i3), bqdVar);
            } else {
                imageView.setBackground(fqd.Z(an.M(12.0f), glbVar.O));
            }
            invalidate();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
