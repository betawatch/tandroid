// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c69 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r28 b;

    public /* synthetic */ c69(r28 r28Var, byte b) {
        this.a = b;
        this.b = r28Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        r28 r28Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                u89 u89Var = ((ProfileActivity) r28Var).g1;
                if (u89Var == null || !u89Var.c) {
                    return 0;
                }
                return u89Var.f;
            default:
                return mr2.f(((f8a) r28Var).X, -1290001879, 1375731712);
        }
    }
}
