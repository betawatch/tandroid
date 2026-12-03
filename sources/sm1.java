// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ sm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                y25 y25Var = cw1Var.R8;
                y25Var.a((Bitmap) obj2);
                sl0.d(y25Var, cw1Var.fragmentView);
                cw1Var.S8.d();
                break;
            case 1:
                cw1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                cw1Var.V8 = paint;
                Bitmap bitmap = cw1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                cw1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                cw1Var.W8 = new Matrix();
                y25 y25Var2 = cw1Var.R8;
                y25Var2.a((Bitmap) obj2);
                sl0.d(y25Var2, cw1Var.fragmentView);
                cw1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                cw1Var.Uc = false;
                if (!cw1Var.isFinished && c41.a(cw1Var)) {
                    z = true;
                }
                c41 b0 = z ? c41.b0(cw1Var) : c41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, qf6.M0(2131747837, null), qf6.M0(2131747838, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    cw1Var.zd(true);
                    break;
                }
                break;
            case 3:
                cw1Var.z8((Integer) obj, (Boolean) obj2);
                break;
            default:
                cw1Var.A8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
