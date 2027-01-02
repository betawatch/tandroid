// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pca extends a89 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ lda j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pca(lda ldaVar, Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.i3 = b;
        this.j3 = ldaVar;
    }

    @Override // a89
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        lda ldaVar = this.j3;
        switch (b) {
            case 0:
                if (ldaVar.b2 && ldaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= pm.M(f2) + ldaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (ldaVar.b2 && ldaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= pm.M(f2) + ldaVar.A2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        lda ldaVar = this.j3;
        switch (b) {
            case 0:
                a89 a89Var = ldaVar.y1;
                if (a89Var.getVisibility() != 8) {
                    canvas.save();
                    int i = ldaVar.j2;
                    if (ldaVar.b2 && ldaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (a89Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                a89 a89Var2 = ldaVar.y1;
                if (a89Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = ldaVar.j2;
                    if (ldaVar.b2 && ldaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (a89Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
