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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                aa8 aa8Var = (aa8) it.next();
                BitmapDrawable bitmapDrawable = aa8Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = aa8Var.a;
                Rect rect = aa8Var.c;
                if (aa8Var.k) {
                    z = false;
                } else {
                    float y = aa8Var.j ? cz6.y(drawingTime - aa8Var.i, aa8Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = aa8Var.d;
                    float interpolation = interpolator == null ? y : interpolator.getInterpolation(y);
                    int i = (int) (aa8Var.g * interpolation);
                    Rect rect2 = aa8Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = jl4.z(aa8Var.h, 1.0f, interpolation, 1.0f);
                    aa8Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (aa8Var.j && y >= 1.0f) {
                        aa8Var.k = true;
                        si4 si4Var = aa8Var.l;
                        if (si4Var != null) {
                            q77 q77Var = (q77) si4Var.c;
                            q77Var.d0.remove((x87) si4Var.b);
                            q77Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !aa8Var.k;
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
