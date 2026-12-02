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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                uy7 uy7Var = (uy7) it.next();
                BitmapDrawable bitmapDrawable = uy7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = uy7Var.a;
                Rect rect = uy7Var.c;
                if (uy7Var.k) {
                    z = false;
                } else {
                    float x = uy7Var.j ? rw6.x(drawingTime - uy7Var.i, uy7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = uy7Var.d;
                    float interpolation = interpolator == null ? x : interpolator.getInterpolation(x);
                    int i = (int) (uy7Var.g * interpolation);
                    Rect rect2 = uy7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = nf4.A(uy7Var.h, 1.0f, interpolation, 1.0f);
                    uy7Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (uy7Var.j && x >= 1.0f) {
                        uy7Var.k = true;
                        zo4 zo4Var = uy7Var.l;
                        if (zo4Var != null) {
                            ey6 ey6Var = (ey6) zo4Var.c;
                            ey6Var.a0.remove((mz6) zo4Var.b);
                            ey6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !uy7Var.k;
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
