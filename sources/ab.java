// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ab extends Drawable {
    public final /* synthetic */ byte a;
    public final mob b;
    public final /* synthetic */ cb c;

    public ab(cb cbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = cbVar;
                this.b = new mob(str, 14.0f, hl.o());
                break;
            default:
                this.c = cbVar;
                this.b = new mob(str, 14.0f, hl.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        cb cbVar = this.c;
        mob mobVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (mobVar.c / 2.0f), getBounds().centerY(), 1.0f, cbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (mobVar.c / 2.0f), getBounds().centerY(), 1.0f, cbVar.s, canvas);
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
