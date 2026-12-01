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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                ty7 ty7Var = (ty7) it.next();
                BitmapDrawable bitmapDrawable = ty7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = ty7Var.a;
                Rect rect = ty7Var.c;
                if (ty7Var.k) {
                    z = false;
                } else {
                    float x = ty7Var.j ? sw6.x(drawingTime - ty7Var.i, ty7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = ty7Var.d;
                    float interpolation = interpolator == null ? x : interpolator.getInterpolation(x);
                    int i = (int) (ty7Var.g * interpolation);
                    Rect rect2 = ty7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = of4.A(ty7Var.h, 1.0f, interpolation, 1.0f);
                    ty7Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (ty7Var.j && x >= 1.0f) {
                        ty7Var.k = true;
                        ap4 ap4Var = ty7Var.l;
                        if (ap4Var != null) {
                            fy6 fy6Var = (fy6) ap4Var.c;
                            fy6Var.a0.remove((nz6) ap4Var.b);
                            fy6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !ty7Var.k;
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
