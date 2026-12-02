// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class l7c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ oo5 a;

    public l7c(oo5 oo5Var) {
        this.a = oo5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        oo5 oo5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, oo5Var.a, oo5Var.b, Shader.TileMode.CLAMP);
    }
}
