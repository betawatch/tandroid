// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l5b extends ImageReceiver {
    public final /* synthetic */ kqb K1;
    public final /* synthetic */ m5b L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5b(m5b m5bVar, kqb kqbVar) {
        super(null);
        this.L1 = m5bVar;
        this.K1 = kqbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        m5b m5bVar = this.L1;
        ImageView imageView = m5bVar.K;
        if ((drawable instanceof BitmapDrawable) && m5bVar.L == 0) {
            int J0 = gl.J0(((BitmapDrawable) drawable).getBitmap());
            m5bVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = pqb.q5;
                kqb kqbVar = this.K1;
                m5bVar.L = pqb.v0(i3, kqbVar);
                nrb.B(imageView, pqb.b0(gl.M(12.0f), m5bVar.L), nrb.M(i3), kqbVar);
            } else {
                imageView.setBackground(pqb.b0(gl.M(12.0f), m5bVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
