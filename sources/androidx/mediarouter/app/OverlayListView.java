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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                p48 p48Var = (p48) it.next();
                BitmapDrawable bitmapDrawable = p48Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = p48Var.a;
                Rect rect = p48Var.c;
                if (p48Var.k) {
                    z = false;
                } else {
                    float d = p48Var.j ? j47.d(drawingTime - p48Var.i, p48Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = p48Var.d;
                    float interpolation = interpolator == null ? d : interpolator.getInterpolation(d);
                    int i = (int) (p48Var.g * interpolation);
                    Rect rect2 = p48Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = ho4.z(p48Var.h, 1.0f, interpolation, 1.0f);
                    p48Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (p48Var.j && d >= 1.0f) {
                        p48Var.k = true;
                        xq4 xq4Var = p48Var.l;
                        if (xq4Var != null) {
                            l27 l27Var = (l27) xq4Var.c;
                            l27Var.a0.remove((s37) xq4Var.b);
                            l27Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !p48Var.k;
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
