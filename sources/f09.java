// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f09 extends Drawable {
    public final /* synthetic */ byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public f09(cna cnaVar) {
        this.a = (byte) 1;
        int M = pl.M(16.0f);
        int M2 = pl.M(16.0f);
        int i = lvb.d6;
        hvb hvbVar = cnaVar.c;
        this.b = lvb.c0(M, M2, lvb.v(lvb.v0(i, hvbVar), lvb.p1(0.04f, lvb.v0(lvb.G6, hvbVar))));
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
                rect.inset(pl.M(2.0f), pl.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                break;
            default:
                rect.set(getBounds());
                rect.inset(pl.M(2.0f), pl.M(8.0f));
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

    public f09(ana anaVar) {
        this.a = (byte) 0;
        this.b = lvb.c0(pl.M(16.0f), pl.M(16.0f), 0);
        this.c = new Rect();
    }
}
