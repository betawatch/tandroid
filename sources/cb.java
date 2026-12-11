// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class cb extends Drawable {
    public final /* synthetic */ byte a;
    public final ysb b;
    public final /* synthetic */ eb c;

    public cb(eb ebVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = ebVar;
                this.b = new ysb(str, 14.0f, am.o());
                break;
            default:
                this.c = ebVar;
                this.b = new ysb(str, 14.0f, am.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        eb ebVar = this.c;
        ysb ysbVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (ysbVar.c / 2.0f), getBounds().centerY(), 1.0f, ebVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (ysbVar.c / 2.0f), getBounds().centerY(), 1.0f, ebVar.s, canvas);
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
