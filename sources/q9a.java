// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q9a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ s9a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9a(s9a s9aVar, Context context) {
        super(context);
        this.d = s9aVar;
        this.a = new Paint(1);
        this.b = jwb.w0(jwb.h5, s9aVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(68.0f), new int[]{jwb.r1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = jwb.w0(jwb.h5, this.d.H0);
        if (w0 != this.b) {
            this.b = w0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(68.0f), new int[]{jwb.r1(0.0f, w0), w0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
