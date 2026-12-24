// default package

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qy0 extends DrawableWrapper {
    public final /* synthetic */ byte a = 0;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy0(ScrollSlidingTextTabStrip scrollSlidingTextTabStrip, tx9 tx9Var) {
        super(tx9Var);
        this.b = scrollSlidingTextTabStrip;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        switch (this.a) {
            case 0:
                return (ColorFilter) this.b;
            default:
                return super.getColorFilter();
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        switch (this.a) {
            case 1:
                if (((ScrollSlidingTextTabStrip) this.b).m0) {
                    rect.set(0, 0, 0, 0);
                    return false;
                }
                rect.set(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                return true;
            default:
                return super.getPadding(rect);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 1:
                Drawable drawable = getDrawable();
                if (drawable != null) {
                    ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                    int height = rect.height();
                    int i = ScrollSlidingTextTabStrip.q0;
                    int d = scrollSlidingTextTabStrip.d(height);
                    drawable.setBounds(bm.M(4.0f) + rect.left, rect.top + d, rect.right - bm.M(4.0f), rect.bottom - d);
                    break;
                }
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                this.b = colorFilter;
                super.setColorFilter(colorFilter);
                break;
            default:
                super.setColorFilter(colorFilter);
                break;
        }
    }

    public /* synthetic */ qy0(Drawable drawable) {
        super(drawable);
    }
}
