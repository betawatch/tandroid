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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                px7 px7Var = (px7) it.next();
                BitmapDrawable bitmapDrawable = px7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = px7Var.a;
                Rect rect = px7Var.c;
                if (px7Var.k) {
                    z = false;
                } else {
                    float x = px7Var.j ? uv6.x(drawingTime - px7Var.i, px7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = px7Var.d;
                    float interpolation = interpolator == null ? x : interpolator.getInterpolation(x);
                    int i = (int) (px7Var.g * interpolation);
                    Rect rect2 = px7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = se4.A(px7Var.h, 1.0f, interpolation, 1.0f);
                    px7Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (px7Var.j && x >= 1.0f) {
                        px7Var.k = true;
                        wn4 wn4Var = px7Var.l;
                        if (wn4Var != null) {
                            hx6 hx6Var = (hx6) wn4Var.c;
                            hx6Var.a0.remove((oy6) wn4Var.b);
                            hx6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !px7Var.k;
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
