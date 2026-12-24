// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lka extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ nka d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lka(nka nkaVar, Context context) {
        super(context);
        this.d = nkaVar;
        this.a = new Paint(1);
        this.b = l8c.u0(l8c.b5, nkaVar.K0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(68.0f), new int[]{l8c.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = l8c.u0(l8c.b5, this.d.K0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(68.0f), new int[]{l8c.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
