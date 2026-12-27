// default package

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mw7 implements cje {
    public final /* synthetic */ byte a;
    public final sie b;

    public mw7() {
        this.a = (byte) 1;
        this.b = new rv8();
    }

    @Override // cje
    public final eje a(Context context, kq2 kq2Var, dje djeVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        sie sieVar = this.b;
        switch (b) {
            case 0:
                return new nw7(context, (oj3) sieVar, kq2Var, djeVar, executor, z);
            default:
                try {
                    return ((cje) SingleInputVideoGraph$Factory.class.getConstructor(sie.class).newInstance((rv8) sieVar)).a(context, kq2Var, djeVar, executor, j, z);
                } catch (Exception e) {
                    pfa.r(e);
                    return null;
                }
        }
    }

    public mw7(oj3 oj3Var) {
        this.a = (byte) 0;
        this.b = oj3Var;
    }
}
