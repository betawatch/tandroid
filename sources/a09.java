// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a09 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;

    public /* synthetic */ a09(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        ax7 ax7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                m29 m29Var = ((ProfileActivity) ax7Var).g1;
                if (m29Var == null || !m29Var.c) {
                    return 0;
                }
                return m29Var.f;
            default:
                return so2.f(((d1a) ax7Var).X, -1290001879, 1375731712);
        }
    }
}
