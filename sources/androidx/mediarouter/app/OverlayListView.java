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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                e28 e28Var = (e28) it.next();
                BitmapDrawable bitmapDrawable = e28Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = e28Var.a;
                Rect rect = e28Var.c;
                if (e28Var.k) {
                    z = false;
                } else {
                    float w = e28Var.j ? j07.w(drawingTime - e28Var.i, e28Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = e28Var.d;
                    float interpolation = interpolator == null ? w : interpolator.getInterpolation(w);
                    int i = (int) (e28Var.g * interpolation);
                    Rect rect2 = e28Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = bh4.A(e28Var.h, 1.0f, interpolation, 1.0f);
                    e28Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (e28Var.j && w >= 1.0f) {
                        e28Var.k = true;
                        kt4 kt4Var = e28Var.l;
                        if (kt4Var != null) {
                            u07 u07Var = (u07) kt4Var.c;
                            u07Var.a0.remove((b27) kt4Var.b);
                            u07Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !e28Var.k;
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
