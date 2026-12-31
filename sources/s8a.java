// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s8a extends bc9 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public s8a(t8a t8aVar) {
        this.a = (byte) 0;
        this.c = t8aVar;
        this.b = new PointF();
    }

    @Override // bc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        switch (this.a) {
            case 1:
                vja vjaVar = (vja) this.b;
                if (vjaVar.h.getAdapter() != ((tla) this.c).H) {
                    if (!(view instanceof wla)) {
                        rect.left = 0;
                        rect.top = 0;
                        rect.bottom = 0;
                        rect.right = 0;
                        break;
                    } else {
                        vjaVar.f((wla) view);
                        int i = tla.s0(vjaVar) ? vjaVar.N.b : 0;
                        rect.set(0, 0, i, i);
                        break;
                    }
                } else {
                    int U = RecyclerView.U(view);
                    rect.left = 0;
                    rect.bottom = 0;
                    wja wjaVar = vjaVar.s;
                    wjaVar.z1();
                    if (U <= wjaVar.U) {
                        rect.top = 0;
                    } else {
                        rect.top = pm.M(2.0f);
                    }
                    rect.right = vjaVar.s.C1(U) ? 0 : pm.M(2.0f);
                    break;
                }
            default:
                super.d(rect, view, recyclerView, oc9Var);
                break;
        }
    }

    @Override // bc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        zpa zpaVar;
        switch (this.a) {
            case 0:
                float height = recyclerView.getHeight();
                float width = recyclerView.getWidth();
                t8a t8aVar = (t8a) this.c;
                p8a p8aVar = t8aVar.n2;
                o8a o8aVar = t8aVar.b2;
                rb9 rb9Var = t8aVar.m1;
                PointF pointF = (PointF) this.b;
                float f2 = 0.0f;
                if (xrf.b(o8aVar, rb9Var, pointF)) {
                    float f3 = pointF.x;
                    height = Math.min(height, pointF.y);
                    f2 = Math.max(0.0f, pointF.y + o8aVar.getMeasuredHeight());
                    f = f3;
                    width = o8aVar.getMeasuredWidth() + f3;
                } else {
                    f = 0.0f;
                }
                if (xrf.b(p8aVar, rb9Var, pointF)) {
                    height = Math.min(height, pointF.y);
                    f2 = Math.max(f2, pointF.y + p8aVar.getMeasuredHeight() + pm.M(12.0f));
                }
                if (height < f2 && (zpaVar = o8aVar.P) != null) {
                    float height2 = (f2 - height) / zpaVar.getHeight();
                    canvas.save();
                    canvas.clipRect(f, height, width, f2);
                    canvas.translate(f, height);
                    canvas.scale(height2, height2);
                    o8aVar.P.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    public s8a(tla tlaVar, vja vjaVar) {
        this.a = (byte) 1;
        this.c = tlaVar;
        this.b = vjaVar;
    }
}
