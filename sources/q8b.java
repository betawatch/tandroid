// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q8b extends ImageReceiver {
    public final /* synthetic */ stb K1;
    public final /* synthetic */ r8b L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8b(r8b r8bVar, stb stbVar) {
        super(null);
        this.L1 = r8bVar;
        this.K1 = stbVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        r8b r8bVar = this.L1;
        ImageView imageView = r8bVar.K;
        if ((drawable instanceof BitmapDrawable) && r8bVar.L == 0) {
            int J0 = ol.J0(((BitmapDrawable) drawable).getBitmap());
            r8bVar.L = J0;
            if (J0 == -1 || J0 == 0) {
                int i3 = xtb.q5;
                stb stbVar = this.K1;
                r8bVar.L = xtb.v0(i3, stbVar);
                vub.B(imageView, xtb.b0(ol.M(12.0f), r8bVar.L), vub.M(i3), stbVar);
            } else {
                imageView.setBackground(xtb.b0(ol.M(12.0f), r8bVar.L));
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
