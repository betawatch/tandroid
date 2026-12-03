// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k7a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ m7a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7a(m7a m7aVar, Context context) {
        super(context);
        this.d = m7aVar;
        this.a = new Paint(1);
        this.b = wtb.v0(wtb.h5, m7aVar.H0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(68.0f), new int[]{wtb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.h5, this.d.H0);
        if (v0 != this.b) {
            this.b = v0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(68.0f), new int[]{wtb.p1(0.0f, v0), v0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
