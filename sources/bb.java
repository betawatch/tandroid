// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bb extends Drawable {
    public final /* synthetic */ byte a;
    public final qfe b;
    public final /* synthetic */ db c;

    public bb(db dbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = dbVar;
                this.b = new qfe(str, 14.0f, nm.o());
                break;
            default:
                this.c = dbVar;
                this.b = new qfe(str, 14.0f, nm.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        db dbVar = this.c;
        qfe qfeVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (qfeVar.c / 2.0f), getBounds().centerY(), 1.0f, dbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (qfeVar.c / 2.0f), getBounds().centerY(), 1.0f, dbVar.s, canvas);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        byte b = this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }
}
