// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ ko1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                za5 za5Var = qx1Var.Y8;
                za5Var.b((Bitmap) obj2);
                rn0.d(za5Var, qx1Var.fragmentView);
                qx1Var.Z8.d();
                break;
            case 1:
                qx1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                qx1Var.c9 = paint;
                Bitmap bitmap = qx1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                qx1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                qx1Var.d9 = new Matrix();
                za5 za5Var2 = qx1Var.Y8;
                za5Var2.b((Bitmap) obj2);
                rn0.d(za5Var2, qx1Var.fragmentView);
                qx1Var.Z8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                qx1Var.ld = false;
                if (!qx1Var.isFinished && w51.a(qx1Var)) {
                    z = true;
                }
                w51 b0 = z ? w51.b0(qx1Var) : w51.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, oo6.M0(2131747688, null), oo6.M0(2131747689, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    qx1Var.Sd(true);
                    break;
                }
                break;
            case 3:
                qx1Var.K8((Integer) obj, (Boolean) obj2);
                break;
            default:
                qx1Var.L8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
