// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ im1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                f45 f45Var = wu1Var.Y8;
                f45Var.b((Bitmap) obj2);
                pm0.d(f45Var, wu1Var.fragmentView);
                wu1Var.Z8.d();
                break;
            case 1:
                wu1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                wu1Var.c9 = paint;
                Bitmap bitmap = wu1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                wu1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                wu1Var.d9 = new Matrix();
                f45 f45Var2 = wu1Var.Y8;
                f45Var2.b((Bitmap) obj2);
                pm0.d(f45Var2, wu1Var.fragmentView);
                wu1Var.Z8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                jxb jxbVar = (jxb) obj2;
                boolean z = false;
                wu1Var.ld = false;
                if (!wu1Var.isFinished && j41.a(wu1Var)) {
                    z = true;
                }
                j41 b0 = z ? j41.b0(wu1Var) : j41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, rf6.M0(2131747655, null), rf6.M0(2131747656, null)).j();
                } else {
                    b0.Z(jxbVar).j();
                }
                if (z) {
                    wu1Var.Ud(true);
                    break;
                }
                break;
            case 3:
                wu1Var.K8((Integer) obj, (Boolean) obj2);
                break;
            default:
                wu1Var.L8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
