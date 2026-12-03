// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ qm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                w25 w25Var = bw1Var.R8;
                w25Var.a((Bitmap) obj2);
                rl0.d(w25Var, bw1Var.fragmentView);
                bw1Var.S8.d();
                break;
            case 1:
                bw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                bw1Var.V8 = paint;
                Bitmap bitmap = bw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                bw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                bw1Var.W8 = new Matrix();
                w25 w25Var2 = bw1Var.R8;
                w25Var2.a((Bitmap) obj2);
                rl0.d(w25Var2, bw1Var.fragmentView);
                bw1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                bw1Var.Uc = false;
                if (!bw1Var.isFinished && b41.a(bw1Var)) {
                    z = true;
                }
                b41 b0 = z ? b41.b0(bw1Var) : b41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, of6.M0(2131747837, null), of6.M0(2131747838, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    bw1Var.zd(true);
                    break;
                }
                break;
            case 3:
                bw1Var.z8((Integer) obj, (Boolean) obj2);
                break;
            default:
                bw1Var.A8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
