// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o30 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;

    public /* synthetic */ o30(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = a50Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                a50Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
