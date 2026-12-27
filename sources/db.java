// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class db extends Drawable {
    public final /* synthetic */ byte a;
    public final vmd b;
    public final /* synthetic */ fb c;

    public db(fb fbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = fbVar;
                this.b = new vmd(str, 14.0f, an.o());
                break;
            default:
                this.c = fbVar;
                this.b = new vmd(str, 14.0f, an.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        fb fbVar = this.c;
        vmd vmdVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (vmdVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (vmdVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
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
