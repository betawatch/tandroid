// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rv2 extends qv2 {
    public final oua d;

    public rv2() {
        super((byte) 0);
        this.d = new oua(Shader.TileMode.CLAMP);
    }

    @Override // iid
    public final void t0(Canvas canvas, vhd vhdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(vhdVar.c(), vhdVar);
        Bitmap a = vhdVar.a();
        oua ouaVar = this.d;
        boolean c = r | ouaVar.c(a);
        ouaVar.d.setLocalMatrix(vhdVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ouaVar.d, ((oua) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, vhdVar);
    }
}
