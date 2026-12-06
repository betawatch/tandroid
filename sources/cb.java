// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cb extends Drawable {
    public final /* synthetic */ byte a;
    public final hsb b;
    public final /* synthetic */ eb c;

    public cb(eb ebVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = ebVar;
                this.b = new hsb(str, 14.0f, ul.o());
                break;
            default:
                this.c = ebVar;
                this.b = new hsb(str, 14.0f, ul.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        eb ebVar = this.c;
        hsb hsbVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (hsbVar.c / 2.0f), getBounds().centerY(), 1.0f, ebVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (hsbVar.c / 2.0f), getBounds().centerY(), 1.0f, ebVar.s, canvas);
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
