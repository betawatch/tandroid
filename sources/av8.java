// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class av8 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss7 b;

    public /* synthetic */ av8(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        ss7 ss7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                jx8 jx8Var = ((ProfileActivity) ss7Var).g1;
                if (jx8Var == null || !jx8Var.c) {
                    return 0;
                }
                return jx8Var.f;
            default:
                return en2.f(((ev9) ss7Var).X, -1290001879, 1375731712);
        }
    }
}
