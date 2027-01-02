// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class db extends Drawable {
    public final /* synthetic */ byte a;
    public final tre b;
    public final /* synthetic */ fb c;

    public db(fb fbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = fbVar;
                this.b = new tre(str, 14.0f, pm.o());
                break;
            default:
                this.c = fbVar;
                this.b = new tre(str, 14.0f, pm.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        fb fbVar = this.c;
        tre treVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (treVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (treVar.c / 2.0f), getBounds().centerY(), 1.0f, fbVar.s, canvas);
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
