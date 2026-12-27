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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ya8 ya8Var = (ya8) it.next();
                BitmapDrawable bitmapDrawable = ya8Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = ya8Var.a;
                Rect rect = ya8Var.c;
                if (ya8Var.k) {
                    z = false;
                } else {
                    float y = ya8Var.j ? qz6.y(drawingTime - ya8Var.i, ya8Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = ya8Var.d;
                    float interpolation = interpolator == null ? y : interpolator.getInterpolation(y);
                    int i = (int) (ya8Var.g * interpolation);
                    Rect rect2 = ya8Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = kl4.z(ya8Var.h, 1.0f, interpolation, 1.0f);
                    ya8Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (ya8Var.j && y >= 1.0f) {
                        ya8Var.k = true;
                        ti4 ti4Var = ya8Var.l;
                        if (ti4Var != null) {
                            e87 e87Var = (e87) ti4Var.c;
                            e87Var.d0.remove((l97) ti4Var.b);
                            e87Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !ya8Var.k;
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
