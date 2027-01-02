// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r20 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;

    public /* synthetic */ r20(d40 d40Var, byte b) {
        this.a = b;
        this.b = d40Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                d40Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                x7 x7Var = d40Var.P1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                d40Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
