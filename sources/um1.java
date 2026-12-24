// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ um1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                t55 t55Var = zv1Var.T8;
                t55Var.b((Bitmap) obj2);
                dm0.d(t55Var, zv1Var.fragmentView);
                zv1Var.U8.d();
                break;
            case 1:
                zv1Var.V8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                zv1Var.X8 = paint;
                Bitmap bitmap = zv1Var.V8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                zv1Var.W8 = bitmapShader;
                paint.setShader(bitmapShader);
                zv1Var.Y8 = new Matrix();
                t55 t55Var2 = zv1Var.T8;
                t55Var2.b((Bitmap) obj2);
                dm0.d(t55Var2, zv1Var.fragmentView);
                zv1Var.U8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                zv1Var.fd = false;
                if (!zv1Var.isFinished && j41.a(zv1Var)) {
                    z = true;
                }
                j41 b0 = z ? j41.b0(zv1Var) : j41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, wi6.M0(2131747716, null), wi6.M0(2131747717, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    zv1Var.Ed(true);
                    break;
                }
                break;
            case 3:
                zv1Var.y8((Integer) obj, (Boolean) obj2);
                break;
            default:
                zv1Var.z8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
