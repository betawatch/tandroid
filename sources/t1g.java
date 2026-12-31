// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class t1g extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1g(y1g y1gVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = y1gVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.a) {
            case 0:
                y1g y1gVar = this.b;
                if (y1gVar.c1 > 0.0f) {
                    boolean z = y1gVar.b1;
                    float f = y1gVar.Y0;
                    float B = z ? loa.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
                    boolean z2 = y1gVar.b1;
                    float f2 = (z2 || B >= 1.0f) ? -1.0f : y1gVar.c1 * 1.2f * B;
                    x1g x1gVar = y1gVar.W0;
                    if (x1gVar == null || B >= 1.0f) {
                        canvas2 = canvas;
                    } else {
                        float f3 = z2 ? 1.0f - B : 1.0f;
                        canvas2 = canvas;
                        y1gVar.t(canvas2, x1gVar, f3, f2, true);
                    }
                    x1g x1gVar2 = y1gVar.X0;
                    if (x1gVar2 != null) {
                        y1gVar.t(canvas2, x1gVar2, y1gVar.b1 ? B : 1.0f, f2, false);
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
