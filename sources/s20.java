// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s20 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;

    public /* synthetic */ s20(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                e40Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = e40Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                e40Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
