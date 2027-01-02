// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g4a extends j89 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public g4a(h4a h4aVar) {
        this.a = (byte) 0;
        this.c = h4aVar;
        this.b = new PointF();
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        switch (this.a) {
            case 1:
                ffa ffaVar = (ffa) this.b;
                if (ffaVar.h.getAdapter() != ((yga) this.c).H) {
                    if (!(view instanceof bha)) {
                        rect.left = 0;
                        rect.top = 0;
                        rect.bottom = 0;
                        rect.right = 0;
                        break;
                    } else {
                        ffaVar.f((bha) view);
                        int i = yga.s0(ffaVar) ? ffaVar.N.b : 0;
                        rect.set(0, 0, i, i);
                        break;
                    }
                } else {
                    int U = RecyclerView.U(view);
                    rect.left = 0;
                    rect.bottom = 0;
                    gfa gfaVar = ffaVar.s;
                    gfaVar.z1();
                    if (U <= gfaVar.U) {
                        rect.top = 0;
                    } else {
                        rect.top = pm.M(2.0f);
                    }
                    rect.right = ffaVar.s.C1(U) ? 0 : pm.M(2.0f);
                    break;
                }
            default:
                super.d(rect, view, recyclerView, w89Var);
                break;
        }
    }

    @Override // j89
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        dla dlaVar;
        switch (this.a) {
            case 0:
                float height = recyclerView.getHeight();
                float width = recyclerView.getWidth();
                h4a h4aVar = (h4a) this.c;
                d4a d4aVar = h4aVar.n2;
                c4a c4aVar = h4aVar.b2;
                a89 a89Var = h4aVar.m1;
                PointF pointF = (PointF) this.b;
                float f2 = 0.0f;
                if (vrf.b(c4aVar, a89Var, pointF)) {
                    float f3 = pointF.x;
                    height = Math.min(height, pointF.y);
                    f2 = Math.max(0.0f, pointF.y + c4aVar.getMeasuredHeight());
                    f = f3;
                    width = c4aVar.getMeasuredWidth() + f3;
                } else {
                    f = 0.0f;
                }
                if (vrf.b(d4aVar, a89Var, pointF)) {
                    height = Math.min(height, pointF.y);
                    f2 = Math.max(f2, pointF.y + d4aVar.getMeasuredHeight() + pm.M(12.0f));
                }
                if (height < f2 && (dlaVar = c4aVar.P) != null) {
                    float height2 = (f2 - height) / dlaVar.getHeight();
                    canvas.save();
                    canvas.clipRect(f, height, width, f2);
                    canvas.translate(f, height);
                    canvas.scale(height2, height2);
                    c4aVar.P.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    public g4a(yga ygaVar, ffa ffaVar) {
        this.a = (byte) 1;
        this.c = ygaVar;
        this.b = ffaVar;
    }
}
