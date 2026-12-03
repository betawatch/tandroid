// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t10 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;

    public /* synthetic */ t10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController y = MediaController.y();
                v7 v7Var = f30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                y.n0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                f30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
