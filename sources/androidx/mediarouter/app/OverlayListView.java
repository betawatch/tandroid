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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                cb8 cb8Var = (cb8) it.next();
                BitmapDrawable bitmapDrawable = cb8Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = cb8Var.a;
                Rect rect = cb8Var.c;
                if (cb8Var.k) {
                    z = false;
                } else {
                    float x = cb8Var.j ? yz6.x(drawingTime - cb8Var.i, cb8Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = cb8Var.d;
                    float interpolation = interpolator == null ? x : interpolator.getInterpolation(x);
                    int i = (int) (cb8Var.g * interpolation);
                    Rect rect2 = cb8Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = rl4.z(cb8Var.h, 1.0f, interpolation, 1.0f);
                    cb8Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (cb8Var.j && x >= 1.0f) {
                        cb8Var.k = true;
                        aj4 aj4Var = cb8Var.l;
                        if (aj4Var != null) {
                            l87 l87Var = (l87) aj4Var.c;
                            l87Var.d0.remove((t97) aj4Var.b);
                            l87Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !cb8Var.k;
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
