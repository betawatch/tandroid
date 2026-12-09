// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e20 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q30 b;

    public /* synthetic */ e20(q30 q30Var, byte b) {
        this.a = b;
        this.b = q30Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                q30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                x7 x7Var = q30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                q30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
