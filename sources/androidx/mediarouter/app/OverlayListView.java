package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class OverlayListView extends ListView {
    public final ArrayList a;

    public OverlayListView(Context context) {
        super(context);
        this.a = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        super.onDraw(canvas);
        ArrayList arrayList = this.a;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t18 t18Var = (t18) it.next();
                BitmapDrawable bitmapDrawable = t18Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = t18Var.a;
                Rect rect = t18Var.c;
                if (t18Var.k) {
                    z = false;
                } else {
                    float w = t18Var.j ? xz6.w(drawingTime - t18Var.i, t18Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = t18Var.d;
                    float interpolation = interpolator == null ? w : interpolator.getInterpolation(w);
                    int i = (int) (t18Var.g * interpolation);
                    Rect rect2 = t18Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = ah4.A(t18Var.h, 1.0f, interpolation, 1.0f);
                    t18Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (t18Var.j && w >= 1.0f) {
                        t18Var.k = true;
                        it4 it4Var = t18Var.l;
                        if (it4Var != null) {
                            i07 i07Var = (i07) it4Var.c;
                            i07Var.a0.remove((p17) it4Var.b);
                            i07Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !t18Var.k;
                }
                if (!z) {
                    it.remove();
                }
            }
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }
}
