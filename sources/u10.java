// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u10 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;

    public /* synthetic */ u10(g30 g30Var, byte b) {
        this.a = b;
        this.b = g30Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                g30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                v7 v7Var = g30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                g30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
