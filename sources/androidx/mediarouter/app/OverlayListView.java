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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                jw7 jw7Var = (jw7) it.next();
                BitmapDrawable bitmapDrawable = jw7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = jw7Var.a;
                Rect rect = jw7Var.c;
                if (jw7Var.k) {
                    z = false;
                } else {
                    float w = jw7Var.j ? uv6.w(drawingTime - jw7Var.i, jw7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = jw7Var.d;
                    float interpolation = interpolator == null ? w : interpolator.getInterpolation(w);
                    int i = (int) (jw7Var.g * interpolation);
                    Rect rect2 = jw7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = me4.A(jw7Var.h, 1.0f, interpolation, 1.0f);
                    jw7Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (jw7Var.j && w >= 1.0f) {
                        jw7Var.k = true;
                        rn4 rn4Var = jw7Var.l;
                        if (rn4Var != null) {
                            fw6 fw6Var = (fw6) rn4Var.c;
                            fw6Var.a0.remove((nx6) rn4Var.b);
                            fw6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !jw7Var.k;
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
