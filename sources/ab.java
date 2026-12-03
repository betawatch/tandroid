// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ab extends Drawable {
    public final /* synthetic */ byte a;
    public final nqb b;
    public final /* synthetic */ cb c;

    public ab(cb cbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = cbVar;
                this.b = new nqb(str, 14.0f, ol.o());
                break;
            default:
                this.c = cbVar;
                this.b = new nqb(str, 14.0f, ol.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        cb cbVar = this.c;
        nqb nqbVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (nqbVar.c / 2.0f), getBounds().centerY(), 1.0f, cbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (nqbVar.c / 2.0f), getBounds().centerY(), 1.0f, cbVar.s, canvas);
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
