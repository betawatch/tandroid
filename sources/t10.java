// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t10 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;

    public /* synthetic */ t10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override // jic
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
