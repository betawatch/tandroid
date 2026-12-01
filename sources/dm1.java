// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm1 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ dm1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                d25 d25Var = ov1Var.R8;
                d25Var.a((Bitmap) obj2);
                fl0.d(d25Var, ov1Var.fragmentView);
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
                d25 d25Var2 = ov1Var.R8;
                d25Var2.a((Bitmap) obj2);
                fl0.d(d25Var2, ov1Var.fragmentView);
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
                    b0.I(R.raw.contact_check, ve6.M0(2131747842, null), ve6.M0(2131747843, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    ov1Var.xd(true);
                    break;
                }
                break;
            case 3:
                ov1Var.y8((Integer) obj, (Boolean) obj2);
                break;
            default:
                ov1Var.z8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
