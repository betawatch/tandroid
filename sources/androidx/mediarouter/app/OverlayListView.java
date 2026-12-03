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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                kz7 kz7Var = (kz7) it.next();
                BitmapDrawable bitmapDrawable = kz7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = kz7Var.a;
                Rect rect = kz7Var.c;
                if (kz7Var.k) {
                    z = false;
                } else {
                    float d = kz7Var.j ? x07.d(drawingTime - kz7Var.i, kz7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = kz7Var.d;
                    float interpolation = interpolator == null ? d : interpolator.getInterpolation(d);
                    int i = (int) (kz7Var.g * interpolation);
                    Rect rect2 = kz7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z2 = en4.z(kz7Var.h, 1.0f, interpolation, 1.0f);
                    kz7Var.b = z2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (kz7Var.j && d >= 1.0f) {
                        kz7Var.k = true;
                        up4 up4Var = kz7Var.l;
                        if (up4Var != null) {
                            yy6 yy6Var = (yy6) up4Var.c;
                            yy6Var.a0.remove((g07) up4Var.b);
                            yy6Var.W.notifyDataSetChanged();
                        }
                    }
                    z = !kz7Var.k;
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
