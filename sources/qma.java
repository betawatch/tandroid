// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qma extends ag9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ qna h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qma(qna qnaVar, Context context, rxb rxbVar, byte b) {
        super(context, rxbVar);
        this.g3 = b;
        this.h3 = qnaVar;
    }

    @Override // ag9
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        qna qnaVar = this.h3;
        switch (b) {
            case 0:
                if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + qnaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + qnaVar.x2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        qna qnaVar = this.h3;
        switch (b) {
            case 0:
                ag9 ag9Var = qnaVar.v1;
                if (ag9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = qnaVar.g2;
                    if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ag9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                ag9 ag9Var2 = qnaVar.v1;
                if (ag9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = qnaVar.g2;
                    if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ag9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
