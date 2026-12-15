// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class db extends Drawable {
    public final /* synthetic */ byte a;
    public final mub b;
    public final /* synthetic */ fb c;

    public db(fb fbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = fbVar;
                this.b = new mub(str, 14.0f, bm.o());
                break;
            default:
                this.c = fbVar;
                this.b = new mub(str, 14.0f, bm.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        fb fbVar = this.c;
        mub mubVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (mubVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (mubVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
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
