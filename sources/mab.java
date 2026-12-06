// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mab extends ImageReceiver {
    public final /* synthetic */ nvb K1;
    public final /* synthetic */ nab L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mab(nab nabVar, nvb nvbVar) {
        super(null);
        this.L1 = nabVar;
        this.K1 = nvbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        nab nabVar = this.L1;
        ImageView imageView = nabVar.K;
        if ((drawable instanceof BitmapDrawable) && nabVar.L == 0) {
            int J0 = ul.J0(((BitmapDrawable) drawable).getBitmap());
            nabVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = svb.q5;
                nvb nvbVar = this.K1;
                nabVar.L = svb.w0(i3, nvbVar);
                qwb.B(imageView, svb.b0(ul.M(12.0f), nabVar.L), qwb.M(i3), nvbVar);
            } else {
                imageView.setBackground(svb.b0(ul.M(12.0f), nabVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
