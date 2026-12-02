// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mh8 extends ImageView {
    public static final /* synthetic */ int r = 0;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public rkc e;
    public final q53 f;
    public ValueAnimator h;
    public final /* synthetic */ PhotoViewer n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.n = photoViewer;
        this.a = 0;
        this.b = false;
        this.c = false;
        this.d = false;
        this.f = q53.i;
        setAlpha(0.0f);
    }

    public final void a() {
        PhotoViewer photoViewer = this.n;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null || rkcVar.U() == -9223372036854775807L) {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
            }
            setAlpha(0.0f);
            return;
        }
        long max = Math.max(0L, photoViewer.G2.U() - photoViewer.G2.S());
        float max2 = 1.0f - Math.max(Math.min(max / 250.0f, 1.0f), 0.0f);
        if (max2 <= 0.0f) {
            ValueAnimator valueAnimator2 = this.h;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.h = null;
            }
            setAlpha(0.0f);
            return;
        }
        boolean c0 = photoViewer.G2.c0();
        ValueAnimator valueAnimator3 = this.h;
        if (!c0) {
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.h = null;
            }
            setAlpha(max2);
            return;
        }
        if (valueAnimator3 == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 1.0f);
            this.h = ofFloat;
            ofFloat.addUpdateListener(new ws7(this, (byte) 11));
            this.h.setDuration(max);
            this.h.setInterpolator(this.f);
            this.h.start();
            setAlpha(max2);
        }
    }
}
