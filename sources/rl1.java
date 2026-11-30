// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl1 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ rl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                k05 k05Var = cv1Var.Q8;
                k05Var.a((Bitmap) obj2);
                uk0.c(k05Var, cv1Var.fragmentView);
                cv1Var.R8.d();
                break;
            case 1:
                cv1Var.S8 = (Bitmap) obj;
                Paint paint = new Paint(1);
                cv1Var.U8 = paint;
                Bitmap bitmap = cv1Var.S8;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                cv1Var.T8 = bitmapShader;
                paint.setShader(bitmapShader);
                cv1Var.V8 = new Matrix();
                k05 k05Var2 = cv1Var.Q8;
                k05Var2.a((Bitmap) obj2);
                uk0.c(k05Var2, cv1Var.fragmentView);
                cv1Var.R8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z = false;
                cv1Var.Rc = false;
                if (!cv1Var.isFinished && e31.a(cv1Var)) {
                    z = true;
                }
                e31 b0 = z ? e31.b0(cv1Var) : e31.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, sc6.M0(2131747842, null), sc6.M0(2131747843, null)).j();
                } else {
                    b0.Z(tL_error).j();
                }
                if (z) {
                    cv1Var.yd(true);
                    break;
                }
                break;
            case 3:
                cv1Var.z8((Integer) obj, (Boolean) obj2);
                break;
            default:
                cv1Var.A8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
