// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r6b extends ImageReceiver {
    public final /* synthetic */ trb K1;
    public final /* synthetic */ s6b L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6b(s6b s6bVar, trb trbVar) {
        super(null);
        this.L1 = s6bVar;
        this.K1 = trbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        s6b s6bVar = this.L1;
        ImageView imageView = s6bVar.K;
        if ((drawable instanceof BitmapDrawable) && s6bVar.L == 0) {
            int J0 = hl.J0(((BitmapDrawable) drawable).getBitmap());
            s6bVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = xrb.q5;
                trb trbVar = this.K1;
                s6bVar.L = xrb.v0(i3, trbVar);
                vsb.B(imageView, xrb.b0(hl.M(12.0f), s6bVar.L), vsb.M(i3), trbVar);
            } else {
                imageView.setBackground(xrb.b0(hl.M(12.0f), s6bVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
