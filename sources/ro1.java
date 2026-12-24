// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ ro1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                gb5 gb5Var = yx1Var.X8;
                gb5Var.b((Bitmap) obj2);
                vn0.d(gb5Var, yx1Var.fragmentView);
                yx1Var.Y8.d();
                break;
            case 1:
                yx1Var.Z8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                yx1Var.b9 = paint;
                Bitmap bitmap = yx1Var.Z8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                yx1Var.a9 = bitmapShader;
                paint.setShader(bitmapShader);
                yx1Var.c9 = new Matrix();
                gb5 gb5Var2 = yx1Var.X8;
                gb5Var2.b((Bitmap) obj2);
                vn0.d(gb5Var2, yx1Var.fragmentView);
                yx1Var.Y8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                yx1Var.kd = false;
                if (!yx1Var.isFinished && d61.a(yx1Var)) {
                    z = true;
                }
                d61 b0 = z ? d61.b0(yx1Var) : d61.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, xo6.M0(2131747685, null), xo6.M0(2131747686, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    yx1Var.Nd(true);
                    break;
                }
                break;
            case 3:
                yx1Var.G8((Integer) obj, (Boolean) obj2);
                break;
            default:
                yx1Var.H8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
