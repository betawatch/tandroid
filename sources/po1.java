// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ po1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                eb5 eb5Var = wx1Var.X8;
                eb5Var.b((Bitmap) obj2);
                un0.d(eb5Var, wx1Var.fragmentView);
                wx1Var.Y8.d();
                break;
            case 1:
                wx1Var.Z8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                wx1Var.b9 = paint;
                Bitmap bitmap = wx1Var.Z8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                wx1Var.a9 = bitmapShader;
                paint.setShader(bitmapShader);
                wx1Var.c9 = new Matrix();
                eb5 eb5Var2 = wx1Var.X8;
                eb5Var2.b((Bitmap) obj2);
                un0.d(eb5Var2, wx1Var.fragmentView);
                wx1Var.Y8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                wx1Var.kd = false;
                if (!wx1Var.isFinished && b61.a(wx1Var)) {
                    z = true;
                }
                b61 b0 = z ? b61.b0(wx1Var) : b61.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, uo6.M0(2131747688, null), uo6.M0(2131747689, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    wx1Var.Od(true);
                    break;
                }
                break;
            case 3:
                wx1Var.H8((Integer) obj, (Boolean) obj2);
                break;
            default:
                wx1Var.I8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
