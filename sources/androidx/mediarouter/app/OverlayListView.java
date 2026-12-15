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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                z28 z28Var = (z28) it.next();
                BitmapDrawable bitmapDrawable = z28Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = z28Var.a;
                Rect rect = z28Var.c;
                if (z28Var.k) {
                    z = false;
                } else {
                    float d = z28Var.j ? d37.d(drawingTime - z28Var.i, z28Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = z28Var.d;
                    float interpolation = interpolator == null ? d : interpolator.getInterpolation(d);
                    int i = (int) (z28Var.g * interpolation);
                    Rect rect2 = z28Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = io4.z(z28Var.h, 1.0f, interpolation, 1.0f);
                    z28Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (z28Var.j && d >= 1.0f) {
                        z28Var.k = true;
                        xt4 xt4Var = z28Var.l;
                        if (xt4Var != null) {
                            f17 f17Var = (f17) xt4Var.c;
                            f17Var.a0.remove((m27) xt4Var.b);
                            f17Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !z28Var.k;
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
