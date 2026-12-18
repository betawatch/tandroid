// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uia extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ wia d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uia(wia wiaVar, Context context) {
        super(context);
        this.d = wiaVar;
        this.a = new Paint(1);
        this.b = j6c.u0(j6c.b5, wiaVar.K0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(68.0f), new int[]{j6c.p1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = j6c.u0(j6c.b5, this.d.K0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(68.0f), new int[]{j6c.p1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
