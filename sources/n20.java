// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n20 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z30 b;

    public /* synthetic */ n20(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                z30Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = z30Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                z30Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
