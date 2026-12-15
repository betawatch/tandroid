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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                a38 a38Var = (a38) it.next();
                BitmapDrawable bitmapDrawable = a38Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = a38Var.a;
                Rect rect = a38Var.c;
                if (a38Var.k) {
                    z = false;
                } else {
                    float d = a38Var.j ? e37.d(drawingTime - a38Var.i, a38Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = a38Var.d;
                    float interpolation = interpolator == null ? d : interpolator.getInterpolation(d);
                    int i = (int) (a38Var.g * interpolation);
                    Rect rect2 = a38Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = jo4.z(a38Var.h, 1.0f, interpolation, 1.0f);
                    a38Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (a38Var.j && d >= 1.0f) {
                        a38Var.k = true;
                        yt4 yt4Var = a38Var.l;
                        if (yt4Var != null) {
                            g17 g17Var = (g17) yt4Var.c;
                            g17Var.a0.remove((n27) yt4Var.b);
                            g17Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !a38Var.k;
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
