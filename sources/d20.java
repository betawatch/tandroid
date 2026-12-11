// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d20 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ d20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController y = MediaController.y();
                x7 x7Var = p30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                y.l0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                p30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
