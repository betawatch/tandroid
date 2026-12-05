// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ rm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                g35 g35Var = bw1Var.R8;
                g35Var.a((Bitmap) obj2);
                sl0.d(g35Var, bw1Var.fragmentView);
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
                g35 g35Var2 = bw1Var.R8;
                g35Var2.a((Bitmap) obj2);
                sl0.d(g35Var2, bw1Var.fragmentView);
                bw1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                bw1Var.Zc = false;
                if (!bw1Var.isFinished && c41.a(bw1Var)) {
                    z = true;
                }
                c41 b0 = z ? c41.b0(bw1Var) : c41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, ag6.M0(2131747797, null), ag6.M0(2131747798, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    bw1Var.Ad(true);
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
