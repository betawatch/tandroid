// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d4a extends eu3 {
    public final /* synthetic */ zm0 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ h4a K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4a(h4a h4aVar, Context context, gla glaVar, String str, int i, ave aveVar, zm0 zm0Var, int i2) {
        super(context, glaVar, str, true, i, aveVar);
        this.K = h4aVar;
        this.I = zm0Var;
        this.J = i2;
    }

    @Override // eu3
    public final void b(Editable editable) {
        h1d h1dVar;
        h4a h4aVar = this.K;
        n57 n57Var = h4aVar.g2;
        b9c b9cVar = h4aVar.f2;
        if (b9cVar instanceof ccc) {
            h1dVar = new h1d();
            ((ccc) b9cVar).message = h1dVar;
        } else if (b9cVar instanceof hac) {
            h1dVar = new h1d();
            ((hac) b9cVar).message = h1dVar;
        } else {
            if (!(b9cVar instanceof jac)) {
                return;
            }
            jac jacVar = (jac) b9cVar;
            jacVar.flags |= 16;
            h1dVar = new h1d();
            jacVar.message = h1dVar;
        }
        CharSequence[] charSequenceArr = {h4aVar.n2.getText()};
        h1dVar.entities = ut6.e0(this.J).Z(charSequenceArr, true, true);
        h1dVar.text = charSequenceArr[0].toString();
        n57Var.b6();
        h4aVar.e2.a0(n57Var, true);
        h4aVar.o2.O(true);
        h4aVar.X0(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - pm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        zm0 zm0Var = this.I;
        zm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        zm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // eu3, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(pm.M(16.0f), 0, pm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
