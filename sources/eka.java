// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eka extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ gka d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eka(gka gkaVar, Context context) {
        super(context);
        this.d = gkaVar;
        this.a = new Paint(1);
        this.b = ord.u0(ord.b5, gkaVar.K0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(68.0f), new int[]{ord.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = ord.u0(ord.b5, this.d.K0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(68.0f), new int[]{ord.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
