// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g10 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;

    public /* synthetic */ g10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                s20Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                v7 v7Var = s20Var.M1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                s20Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
