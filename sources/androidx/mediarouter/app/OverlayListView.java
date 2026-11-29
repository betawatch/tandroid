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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                sw7 sw7Var = (sw7) it.next();
                BitmapDrawable bitmapDrawable = sw7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = sw7Var.a;
                Rect rect = sw7Var.c;
                if (sw7Var.k) {
                    z = false;
                } else {
                    float w = sw7Var.j ? ow6.w(drawingTime - sw7Var.i, sw7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = sw7Var.d;
                    float interpolation = interpolator == null ? w : interpolator.getInterpolation(w);
                    int i = (int) (sw7Var.g * interpolation);
                    Rect rect2 = sw7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = te4.A(sw7Var.h, 1.0f, interpolation, 1.0f);
                    sw7Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (sw7Var.j && w >= 1.0f) {
                        sw7Var.k = true;
                        do4 do4Var = sw7Var.l;
                        if (do4Var != null) {
                            zw6 zw6Var = (zw6) do4Var.c;
                            zw6Var.a0.remove((gy6) do4Var.b);
                            zw6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !sw7Var.k;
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
