// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d9a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ f9a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9a(f9a f9aVar, Context context) {
        super(context);
        this.d = f9aVar;
        this.a = new Paint(1);
        this.b = svb.w0(svb.h5, f9aVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(68.0f), new int[]{svb.r1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = svb.w0(svb.h5, this.d.H0);
        if (w0 != this.b) {
            this.b = w0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(68.0f), new int[]{svb.r1(0.0f, w0), w0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
