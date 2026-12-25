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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                fa8 fa8Var = (fa8) it.next();
                BitmapDrawable bitmapDrawable = fa8Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = fa8Var.a;
                Rect rect = fa8Var.c;
                if (fa8Var.k) {
                    z = false;
                } else {
                    float y = fa8Var.j ? jz6.y(drawingTime - fa8Var.i, fa8Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = fa8Var.d;
                    float interpolation = interpolator == null ? y : interpolator.getInterpolation(y);
                    int i = (int) (fa8Var.g * interpolation);
                    Rect rect2 = fa8Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = pl4.z(fa8Var.h, 1.0f, interpolation, 1.0f);
                    fa8Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (fa8Var.j && y >= 1.0f) {
                        fa8Var.k = true;
                        yi4 yi4Var = fa8Var.l;
                        if (yi4Var != null) {
                            w77 w77Var = (w77) yi4Var.c;
                            w77Var.d0.remove((e97) yi4Var.b);
                            w77Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !fa8Var.k;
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
