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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                jz7 jz7Var = (jz7) it.next();
                BitmapDrawable bitmapDrawable = jz7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = jz7Var.a;
                Rect rect = jz7Var.c;
                if (jz7Var.k) {
                    z = false;
                } else {
                    float w = jz7Var.j ? my6.w(drawingTime - jz7Var.i, jz7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = jz7Var.d;
                    float interpolation = interpolator == null ? w : interpolator.getInterpolation(w);
                    int i = (int) (jz7Var.g * interpolation);
                    Rect rect2 = jz7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = ig4.A(jz7Var.h, 1.0f, interpolation, 1.0f);
                    jz7Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (jz7Var.j && w >= 1.0f) {
                        jz7Var.k = true;
                        sp4 sp4Var = jz7Var.l;
                        if (sp4Var != null) {
                            xy6 xy6Var = (xy6) sp4Var.c;
                            xy6Var.a0.remove((f07) sp4Var.b);
                            xy6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !jz7Var.k;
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
