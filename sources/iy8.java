// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy8 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv7 b;

    public /* synthetic */ iy8(uv7 uv7Var, byte b) {
        this.a = b;
        this.b = uv7Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                v09 v09Var = ((ProfileActivity) uv7Var).g1;
                if (v09Var == null || !v09Var.c) {
                    return 0;
                }
                return v09Var.f;
            default:
                return ro2.f(((kz9) uv7Var).X, -1290001879, 1375731712);
        }
    }
}
