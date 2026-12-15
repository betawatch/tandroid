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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                v28 v28Var = (v28) it.next();
                BitmapDrawable bitmapDrawable = v28Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = v28Var.a;
                Rect rect = v28Var.c;
                if (v28Var.k) {
                    z = false;
                } else {
                    float d = v28Var.j ? a37.d(drawingTime - v28Var.i, v28Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = v28Var.d;
                    float interpolation = interpolator == null ? d : interpolator.getInterpolation(d);
                    int i = (int) (v28Var.g * interpolation);
                    Rect rect2 = v28Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = go4.z(v28Var.h, 1.0f, interpolation, 1.0f);
                    v28Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (v28Var.j && d >= 1.0f) {
                        v28Var.k = true;
                        vt4 vt4Var = v28Var.l;
                        if (vt4Var != null) {
                            c17 c17Var = (c17) vt4Var.c;
                            c17Var.a0.remove((j27) vt4Var.b);
                            c17Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !v28Var.k;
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
