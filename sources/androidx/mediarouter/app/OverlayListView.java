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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                d38 d38Var = (d38) it.next();
                BitmapDrawable bitmapDrawable = d38Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = d38Var.a;
                Rect rect = d38Var.c;
                if (d38Var.k) {
                    z = false;
                } else {
                    float d = d38Var.j ? g37.d(drawingTime - d38Var.i, d38Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = d38Var.d;
                    float interpolation = interpolator == null ? d : interpolator.getInterpolation(d);
                    int i = (int) (d38Var.g * interpolation);
                    Rect rect2 = d38Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = jo4.z(d38Var.h, 1.0f, interpolation, 1.0f);
                    d38Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (d38Var.j && d >= 1.0f) {
                        d38Var.k = true;
                        yt4 yt4Var = d38Var.l;
                        if (yt4Var != null) {
                            i17 i17Var = (i17) yt4Var.c;
                            i17Var.a0.remove((p27) yt4Var.b);
                            i17Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !d38Var.k;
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
