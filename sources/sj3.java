// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sj3 extends bn {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sj3(Drawable drawable, int i, int i2, byte b) {
        super(i, i2, drawable);
        this.e = b;
    }

    @Override // bn, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.e) {
            case 0:
                canvas.save();
                canvas.translate(nm.M(-2.0f), nm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                break;
            case 1:
                canvas.save();
                canvas.translate(nm.M(-2.0f), nm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                break;
            default:
                canvas.save();
                canvas.translate(0.0f, nm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                break;
        }
    }
}
