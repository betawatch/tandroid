// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm1 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ bm1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                j25 j25Var = ku1Var.Y8;
                j25Var.b((Bitmap) obj2);
                mm0.d(j25Var, ku1Var.fragmentView);
                ku1Var.Z8.d();
                break;
            case 1:
                ku1Var.a9 = (Bitmap) obj;
                Paint paint = new Paint(1);
                ku1Var.c9 = paint;
                Bitmap bitmap = ku1Var.a9;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                ku1Var.b9 = bitmapShader;
                paint.setShader(bitmapShader);
                ku1Var.d9 = new Matrix();
                j25 j25Var2 = ku1Var.Y8;
                j25Var2.b((Bitmap) obj2);
                mm0.d(j25Var2, ku1Var.fragmentView);
                ku1Var.Z8.d();
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                bvb bvbVar = (bvb) obj2;
                boolean z = false;
                ku1Var.ld = false;
                if (!ku1Var.isFinished && d41.a(ku1Var)) {
                    z = true;
                }
                d41 b0 = z ? d41.b0(ku1Var) : d41.Y();
                if (bool.booleanValue()) {
                    b0.I(R.raw.contact_check, md6.M0(2131747655, null), md6.M0(2131747656, null)).j();
                } else {
                    b0.Z(bvbVar).j();
                }
                if (z) {
                    ku1Var.Ud(true);
                    break;
                }
                break;
            case 3:
                ku1Var.K8((Integer) obj, (Boolean) obj2);
                break;
            default:
                ku1Var.L8((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
