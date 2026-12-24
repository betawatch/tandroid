// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b79 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f38 b;

    public /* synthetic */ b79(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                t99 t99Var = ((ProfileActivity) f38Var).g1;
                if (t99Var == null || !t99Var.c) {
                    return 0;
                }
                return t99Var.f;
            default:
                return or2.f(((f9a) f38Var).X, -1290001879, 1375731712);
        }
    }
}
