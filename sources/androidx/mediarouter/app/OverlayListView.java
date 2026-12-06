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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                z08 z08Var = (z08) it.next();
                BitmapDrawable bitmapDrawable = z08Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = z08Var.a;
                Rect rect = z08Var.c;
                if (z08Var.k) {
                    z = false;
                } else {
                    float w = z08Var.j ? ez6.w(drawingTime - z08Var.i, z08Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = z08Var.d;
                    float interpolation = interpolator == null ? w : interpolator.getInterpolation(w);
                    int i = (int) (z08Var.g * interpolation);
                    Rect rect2 = z08Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = xg4.A(z08Var.h, 1.0f, interpolation, 1.0f);
                    z08Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (z08Var.j && w >= 1.0f) {
                        z08Var.k = true;
                        et4 et4Var = z08Var.l;
                        if (et4Var != null) {
                            pz6 pz6Var = (pz6) et4Var.c;
                            pz6Var.a0.remove((x07) et4Var.b);
                            pz6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !z08Var.k;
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
