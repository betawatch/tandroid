// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s5a extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ u5a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5a(u5a u5aVar, Context context) {
        super(context);
        this.d = u5aVar;
        this.a = new Paint(1);
        this.b = xrb.v0(xrb.h5, u5aVar.J0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(68.0f), new int[]{xrb.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = xrb.v0(xrb.h5, this.d.J0);
        if (v0 != this.b) {
            this.b = v0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(68.0f), new int[]{xrb.p1(0.0f, v0), v0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
