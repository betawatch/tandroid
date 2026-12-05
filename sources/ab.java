// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ab extends Drawable {
    public final /* synthetic */ byte a;
    public final asb b;
    public final /* synthetic */ cb c;

    public ab(cb cbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = cbVar;
                this.b = new asb(str, 14.0f, pl.o());
                break;
            default:
                this.c = cbVar;
                this.b = new asb(str, 14.0f, pl.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        cb cbVar = this.c;
        asb asbVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (asbVar.c / 2.0f), getBounds().centerY(), 1.0f, cbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (asbVar.c / 2.0f), getBounds().centerY(), 1.0f, cbVar.s, canvas);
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
