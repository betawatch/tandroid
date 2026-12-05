// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u10 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;

    public /* synthetic */ u10(g30 g30Var, byte b) {
        this.a = b;
        this.b = g30Var;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                g30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                w7 w7Var = g30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                w7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                g30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
