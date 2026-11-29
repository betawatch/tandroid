// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v10 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i30 b;

    public /* synthetic */ v10(i30 i30Var, byte b) {
        this.a = b;
        this.b = i30Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                i30Var.R1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                v7 v7Var = i30Var.Q1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                i30Var.b2.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
