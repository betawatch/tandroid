// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ lo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                ab5 ab5Var = rx1Var.Y8;
                ab5Var.b((Bitmap) obj2);
                rn0.d(ab5Var, rx1Var.fragmentView);
                rx1Var.Z8.d();
                break;
            case 1:
                rx1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                rx1Var.c9 = paint;
                Bitmap bitmap = rx1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                rx1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                rx1Var.d9 = new Matrix();
                ab5 ab5Var2 = rx1Var.Y8;
                ab5Var2.b((Bitmap) obj2);
                rn0.d(ab5Var2, rx1Var.fragmentView);
                rx1Var.Z8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                rx1Var.ld = false;
                if (!rx1Var.isFinished && x51.a(rx1Var)) {
                    z = true;
                }
                x51 b0 = z ? x51.b0(rx1Var) : x51.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, qo6.M0(2131747688, null), qo6.M0(2131747689, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    rx1Var.Sd(true);
                    break;
                }
                break;
            case 3:
                rx1Var.K8((Integer) obj, (Boolean) obj2);
                break;
            default:
                rx1Var.L8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
