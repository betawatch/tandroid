// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v25 extends View {
    public final x25 a;
    public String b;

    public v25(Context context) {
        super(context);
        x25 x25Var = new x25(this, 1.0f);
        this.a = x25Var;
        x25Var.setCallback(this);
    }

    public final void a(int i, int i2) {
        ((Paint) this.a.b).setShader(new LinearGradient(0.0f, 0.0f, bm.M(48.0f), bm.M(48.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void b(String str, boolean z) {
        this.b = str;
        this.a.h(z ? 10 : 11, str, z);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        x25 x25Var = this.a;
        x25Var.setBounds(0, 0, width, height);
        x25Var.draw(canvas);
    }

    public CharSequence getText() {
        return this.b;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(50.0f), bm.M(50.0f));
    }

    public void setBackdrop(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.a.e(stargiftattributebackdrop, false, false);
        invalidate();
    }

    public void setColor(int i) {
        this.a.f(i);
    }

    public void setStrokeColor(int i) {
        this.a.r.setColor(i);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.a == drawable || super.verifyDrawable(drawable);
    }
}
