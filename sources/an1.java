// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an1 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ an1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                y65 y65Var = yv1Var.Y8;
                y65Var.b((Bitmap) obj2);
                vm0.d(y65Var, yv1Var.fragmentView);
                yv1Var.Z8.d();
                break;
            case 1:
                yv1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                yv1Var.c9 = paint;
                Bitmap bitmap = yv1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                yv1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                yv1Var.d9 = new Matrix();
                y65 y65Var2 = yv1Var.Y8;
                y65Var2.b((Bitmap) obj2);
                vm0.d(y65Var2, yv1Var.fragmentView);
                yv1Var.Z8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                yv1Var.ld = false;
                if (!yv1Var.isFinished && u41.a(yv1Var)) {
                    z = true;
                }
                u41 b0 = z ? u41.b0(yv1Var) : u41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, ki6.M0(2131747688, null), ki6.M0(2131747689, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    yv1Var.Sd(true);
                    break;
                }
                break;
            case 3:
                yv1Var.K8((Integer) obj, (Boolean) obj2);
                break;
            default:
                yv1Var.L8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
