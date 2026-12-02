// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm1 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ dm1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                c25 c25Var = ov1Var.R8;
                c25Var.a((Bitmap) obj2);
                fl0.d(c25Var, ov1Var.fragmentView);
                ov1Var.S8.d();
                break;
            case 1:
                ov1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                ov1Var.V8 = paint;
                Bitmap bitmap = ov1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ov1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                ov1Var.W8 = new Matrix();
                c25 c25Var2 = ov1Var.R8;
                c25Var2.a((Bitmap) obj2);
                fl0.d(c25Var2, ov1Var.fragmentView);
                ov1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                ov1Var.Uc = false;
                if (!ov1Var.isFinished && p31.a(ov1Var)) {
                    z = true;
                }
                p31 b0 = z ? p31.b0(ov1Var) : p31.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, ue6.M0(2131747837, null), ue6.M0(2131747838, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    ov1Var.yd(true);
                    break;
                }
                break;
            case 3:
                ov1Var.z8((Integer) obj, (Boolean) obj2);
                break;
            default:
                ov1Var.A8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
