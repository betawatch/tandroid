// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class p1g extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u1g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1g(u1g u1gVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = u1gVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.a) {
            case 0:
                u1g u1gVar = this.b;
                if (u1gVar.c1 > 0.0f) {
                    boolean z = u1gVar.b1;
                    float f = u1gVar.Y0;
                    float A = z ? dja.A(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
                    boolean z2 = u1gVar.b1;
                    float f2 = (z2 || A >= 1.0f) ? -1.0f : u1gVar.c1 * 1.2f * A;
                    t1g t1gVar = u1gVar.W0;
                    if (t1gVar == null || A >= 1.0f) {
                        canvas2 = canvas;
                    } else {
                        float f3 = z2 ? 1.0f - A : 1.0f;
                        canvas2 = canvas;
                        u1gVar.t(canvas2, t1gVar, f3, f2, true);
                    }
                    t1g t1gVar2 = u1gVar.X0;
                    if (t1gVar2 != null) {
                        u1gVar.t(canvas2, t1gVar2, u1gVar.b1 ? A : 1.0f, f2, false);
                        break;
                    }
                }
                break;
            default:
                this.b.s(canvas);
                break;
        }
    }
}
