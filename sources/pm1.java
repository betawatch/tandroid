// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ pm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                g15 g15Var = zv1Var.Q8;
                g15Var.a((Bitmap) obj2);
                ul0.c(g15Var, zv1Var.fragmentView);
                zv1Var.R8.d();
                break;
            case 1:
                zv1Var.S8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                zv1Var.U8 = paint;
                Bitmap bitmap = zv1Var.S8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                zv1Var.T8 = bitmapShader;
                paint.setShader(bitmapShader);
                zv1Var.V8 = new Matrix();
                g15 g15Var2 = zv1Var.Q8;
                g15Var2.a((Bitmap) obj2);
                ul0.c(g15Var2, zv1Var.fragmentView);
                zv1Var.R8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                zv1Var.Tc = false;
                if (!zv1Var.isFinished && d41.a(zv1Var)) {
                    z = true;
                }
                d41 b0 = z ? d41.b0(zv1Var) : d41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, nd6.M0(2131747818, null), nd6.M0(2131747819, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    zv1Var.Ad(true);
                    break;
                }
                break;
            case 3:
                zv1Var.A8((Integer) obj, (Boolean) obj2);
                break;
            default:
                zv1Var.B8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
