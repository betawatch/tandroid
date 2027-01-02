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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                yx7 yx7Var = (yx7) it.next();
                BitmapDrawable bitmapDrawable = yx7Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = yx7Var.a;
                Rect rect = yx7Var.c;
                if (yx7Var.k) {
                    z = false;
                } else {
                    float A = yx7Var.j ? tm6.A(drawingTime - yx7Var.i, yx7Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = yx7Var.d;
                    float interpolation = interpolator == null ? A : interpolator.getInterpolation(A);
                    int i = (int) (yx7Var.g * interpolation);
                    Rect rect2 = yx7Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float A2 = vd4.A(yx7Var.h, 1.0f, interpolation, 1.0f);
                    yx7Var.b = A2;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (A2 * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (yx7Var.j && A >= 1.0f) {
                        yx7Var.k = true;
                        cu3 cu3Var = yx7Var.l;
                        if (cu3Var != null) {
                            iw6 iw6Var = (iw6) cu3Var.c;
                            iw6Var.d0.remove((qx6) cu3Var.b);
                            iw6Var.Z.notifyDataSetChanged();
                        }
                    }
                    z = !yx7Var.k;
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
