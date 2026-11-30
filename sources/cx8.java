// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cx8 extends Drawable {
    public final /* synthetic */ byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public cx8(yja yjaVar) {
        this.a = (byte) 1;
        int M = hl.M(16.0f);
        int M2 = hl.M(16.0f);
        int i = xrb.d6;
        trb trbVar = yjaVar.c;
        this.b = xrb.c0(M, M2, xrb.v(xrb.v0(i, trbVar), xrb.p1(0.04f, xrb.v0(xrb.G6, trbVar))));
        this.c = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        ShapeDrawable shapeDrawable = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                rect.set(getBounds());
                rect.inset(hl.M(2.0f), hl.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                break;
            default:
                rect.set(getBounds());
                rect.inset(hl.M(2.0f), hl.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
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
        switch (this.a) {
            case 0:
                this.b.setAlpha(i);
                break;
            default:
                this.b.setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(ColorFilter colorFilter) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    public cx8(wja wjaVar) {
        this.a = (byte) 0;
        this.b = xrb.c0(hl.M(16.0f), hl.M(16.0f), 0);
        this.c = new Rect();
    }
}
