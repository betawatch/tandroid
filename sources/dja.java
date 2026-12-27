// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dja extends View {
    public final Paint a;
    public int b;
    public LinearGradient c;
    public final /* synthetic */ fja d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dja(fja fjaVar, Context context) {
        super(context);
        this.d = fjaVar;
        this.a = new Paint(1);
        this.b = fqd.u0(fqd.b5, fjaVar.K0);
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(68.0f), new int[]{fqd.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = fqd.u0(fqd.b5, this.d.K0);
        if (u0 != this.b) {
            this.b = u0;
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(68.0f), new int[]{fqd.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        Paint paint = this.a;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
