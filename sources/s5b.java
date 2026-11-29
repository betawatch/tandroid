// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s5b extends ImageReceiver {
    public final /* synthetic */ wqb K1;
    public final /* synthetic */ t5b L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5b(t5b t5bVar, wqb wqbVar) {
        super(null);
        this.L1 = t5bVar;
        this.K1 = wqbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        t5b t5bVar = this.L1;
        ImageView imageView = t5bVar.K;
        if ((drawable instanceof BitmapDrawable) && t5bVar.L == 0) {
            int I0 = hm.I0(((BitmapDrawable) drawable).getBitmap());
            t5bVar.L = I0;
            if (I0 == -1 || I0 == 0) {
                int i3 = brb.q5;
                wqb wqbVar = this.K1;
                t5bVar.L = brb.v0(i3, wqbVar);
                asb.B(imageView, brb.b0(hm.L(12.0f), t5bVar.L), asb.M(i3), wqbVar);
            } else {
                imageView.setBackground(brb.b0(hm.L(12.0f), t5bVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
