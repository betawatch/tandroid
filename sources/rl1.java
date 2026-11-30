// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl1 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ rl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                f15 f15Var = cv1Var.R8;
                f15Var.a((Bitmap) obj2);
                uk0.c(f15Var, cv1Var.fragmentView);
                cv1Var.S8.d();
                break;
            case 1:
                cv1Var.T8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                cv1Var.V8 = paint;
                Bitmap bitmap = cv1Var.T8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                cv1Var.U8 = bitmapShader;
                paint.setShader(bitmapShader);
                cv1Var.W8 = new Matrix();
                f15 f15Var2 = cv1Var.R8;
                f15Var2.a((Bitmap) obj2);
                uk0.c(f15Var2, cv1Var.fragmentView);
                cv1Var.S8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                cv1Var.Uc = false;
                if (!cv1Var.isFinished && e31.a(cv1Var)) {
                    z = true;
                }
                e31 b0 = z ? e31.b0(cv1Var) : e31.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, xd6.M0(2131747842, null), xd6.M0(2131747843, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    cv1Var.yd(true);
                    break;
                }
                break;
            case 3:
                cv1Var.y8((Integer) obj, (Boolean) obj2);
                break;
            default:
                cv1Var.z8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
