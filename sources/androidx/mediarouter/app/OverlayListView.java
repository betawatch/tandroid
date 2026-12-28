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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                h38 h38Var = (h38) it.next();
                BitmapDrawable bitmapDrawable = h38Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = h38Var.a;
                Rect rect = h38Var.c;
                if (h38Var.k) {
                    z = false;
                } else {
                    float z2 = h38Var.j ? ss6.z(drawingTime - h38Var.i, h38Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = h38Var.d;
                    float interpolation = interpolator == null ? z2 : interpolator.getInterpolation(z2);
                    int i = (int) (h38Var.g * interpolation);
                    Rect rect2 = h38Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z3 = rh4.z(h38Var.h, 1.0f, interpolation, 1.0f);
                    h38Var.b = z3;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z3 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (h38Var.j && z2 >= 1.0f) {
                        h38Var.k = true;
                        jf4 jf4Var = h38Var.l;
                        if (jf4Var != null) {
                            g17 g17Var = (g17) jf4Var.c;
                            g17Var.d0.remove((o27) jf4Var.b);
                            g17Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !h38Var.k;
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
