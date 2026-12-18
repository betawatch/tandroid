// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ tn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                x95 x95Var = zw1Var.V8;
                x95Var.c((Bitmap) obj2);
                um0.d(x95Var, zw1Var.fragmentView);
                zw1Var.W8.d();
                break;
            case 1:
                zw1Var.X8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                zw1Var.Z8 = paint;
                Bitmap bitmap = zw1Var.X8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                zw1Var.Y8 = bitmapShader;
                paint.setShader(bitmapShader);
                zw1Var.a9 = new Matrix();
                x95 x95Var2 = zw1Var.V8;
                x95Var2.c((Bitmap) obj2);
                um0.d(x95Var2, zw1Var.fragmentView);
                zw1Var.W8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                zw1Var.gd = false;
                if (!zw1Var.isFinished && d51.a(zw1Var)) {
                    z = true;
                }
                d51 b0 = z ? d51.b0(zw1Var) : d51.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, on6.M0(2131747729, null), on6.M0(2131747730, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    zw1Var.Hd(true);
                    break;
                }
                break;
            case 3:
                zw1Var.D8((Integer) obj, (Boolean) obj2);
                break;
            default:
                zw1Var.E8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
