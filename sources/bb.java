// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bb extends Drawable {
    public final /* synthetic */ byte a;
    public final mie b;
    public final /* synthetic */ db c;

    public bb(db dbVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = dbVar;
                this.b = new mie(str, 14.0f, nm.o());
                break;
            default:
                this.c = dbVar;
                this.b = new mie(str, 14.0f, nm.o());
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        db dbVar = this.c;
        mie mieVar = this.b;
        switch (b) {
            case 0:
                this.b.c(getBounds().centerX() - (mieVar.c / 2.0f), getBounds().centerY(), 1.0f, dbVar.s, canvas);
                break;
            default:
                this.b.c(getBounds().centerX() - (mieVar.c / 2.0f), getBounds().centerY(), 1.0f, dbVar.s, canvas);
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
