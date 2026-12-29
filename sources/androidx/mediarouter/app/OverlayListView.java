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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                y48 y48Var = (y48) it.next();
                BitmapDrawable bitmapDrawable = y48Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = y48Var.a;
                Rect rect = y48Var.c;
                if (y48Var.k) {
                    z = false;
                } else {
                    float z2 = y48Var.j ? zt6.z(drawingTime - y48Var.i, y48Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = y48Var.d;
                    float interpolation = interpolator == null ? z2 : interpolator.getInterpolation(z2);
                    int i = (int) (y48Var.g * interpolation);
                    Rect rect2 = y48Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float z3 = sh4.z(y48Var.h, 1.0f, interpolation, 1.0f);
                    y48Var.b = z3;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (z3 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (y48Var.j && z2 >= 1.0f) {
                        y48Var.k = true;
                        kf4 kf4Var = y48Var.l;
                        if (kf4Var != null) {
                            n27 n27Var = (n27) kf4Var.c;
                            n27Var.d0.remove((v37) kf4Var.b);
                            n27Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !y48Var.k;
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
