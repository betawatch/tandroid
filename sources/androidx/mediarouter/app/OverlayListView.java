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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                s08 s08Var = (s08) it.next();
                BitmapDrawable bitmapDrawable = s08Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = s08Var.a;
                Rect rect = s08Var.c;
                if (s08Var.k) {
                    z = false;
                } else {
                    float x = s08Var.j ? wx6.x(drawingTime - s08Var.i, s08Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = s08Var.d;
                    float interpolation = interpolator == null ? x : interpolator.getInterpolation(x);
                    int i = (int) (s08Var.g * interpolation);
                    Rect rect2 = s08Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = tg4.A(s08Var.h, 1.0f, interpolation, 1.0f);
                    s08Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (s08Var.j && x >= 1.0f) {
                        s08Var.k = true;
                        cq4 cq4Var = s08Var.l;
                        if (cq4Var != null) {
                            jz6 jz6Var = (jz6) cq4Var.c;
                            jz6Var.a0.remove((r07) cq4Var.b);
                            jz6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !s08Var.k;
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
