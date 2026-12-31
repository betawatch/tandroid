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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                o08 o08Var = (o08) it.next();
                BitmapDrawable bitmapDrawable = o08Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = o08Var.a;
                Rect rect = o08Var.c;
                if (o08Var.k) {
                    z = false;
                } else {
                    float z2 = o08Var.j ? zo6.z(drawingTime - o08Var.i, o08Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = o08Var.d;
                    float interpolation = interpolator == null ? z2 : interpolator.getInterpolation(z2);
                    int i = (int) (o08Var.g * interpolation);
                    Rect rect2 = o08Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A = of4.A(o08Var.h, 1.0f, interpolation, 1.0f);
                    o08Var.b = A;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (o08Var.j && z2 >= 1.0f) {
                        o08Var.k = true;
                        nw3 nw3Var = o08Var.l;
                        if (nw3Var != null) {
                            qy6 qy6Var = (qy6) nw3Var.c;
                            qy6Var.d0.remove((xz6) nw3Var.b);
                            qy6Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !o08Var.k;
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
