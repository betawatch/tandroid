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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                n98 n98Var = (n98) it.next();
                BitmapDrawable bitmapDrawable = n98Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = n98Var.a;
                Rect rect = n98Var.c;
                if (n98Var.k) {
                    z = false;
                } else {
                    float x = n98Var.j ? ny6.x(drawingTime - n98Var.i, n98Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = n98Var.d;
                    float interpolation = interpolator == null ? x : interpolator.getInterpolation(x);
                    int i = (int) (n98Var.g * interpolation);
                    Rect rect2 = n98Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = nk4.z(n98Var.h, 1.0f, interpolation, 1.0f);
                    n98Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (n98Var.j && x >= 1.0f) {
                        n98Var.k = true;
                        bb4 bb4Var = n98Var.l;
                        if (bb4Var != null) {
                            a77 a77Var = (a77) bb4Var.c;
                            a77Var.d0.remove((h87) bb4Var.b);
                            a77Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !n98Var.k;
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
