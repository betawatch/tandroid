// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class db extends Drawable {
    public final /* synthetic */ byte a;
    public final y2c b;
    public final /* synthetic */ fb c;

    public db(fb fbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = fbVar;
                this.b = new y2c(str, 14.0f, cm.o());
                break;
            default:
                this.c = fbVar;
                this.b = new y2c(str, 14.0f, cm.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        fb fbVar = this.c;
        y2c y2cVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (y2cVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (y2cVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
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
